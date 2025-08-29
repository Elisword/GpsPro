package aikfk.gpsPro.dws;

import aikfk.flink.data.*;
import aikfk.gpsPro.common.catalog.FlinkCatalog;
import aikfk.gpsPro.common.entity.DwsTaxiGpsInfoRangePOJO;
import aikfk.gpsPro.common.entity.TaxiGpsInfoWidePOJO;
import aikfk.gpsPro.common.transform.OdsTaxiGpsTransform;
import aikfk.gpsPro.common.util.ReadSQLFile;
import org.apache.commons.collections.IteratorUtils;
import org.apache.flink.api.common.eventtime.*;
import org.apache.flink.api.common.functions.AggregateFunction;
import org.apache.flink.api.common.functions.MapFunction;
import org.apache.flink.api.java.functions.KeySelector;
import org.apache.flink.streaming.api.datastream.DataStream;
import org.apache.flink.streaming.api.datastream.SingleOutputStreamOperator;
import org.apache.flink.streaming.api.environment.StreamExecutionEnvironment;
import org.apache.flink.streaming.api.functions.ProcessFunction;
import org.apache.flink.streaming.api.functions.windowing.ProcessWindowFunction;
import org.apache.flink.streaming.api.windowing.assigners.TumblingEventTimeWindows;
import org.apache.flink.streaming.api.windowing.time.Time;
import org.apache.flink.streaming.api.windowing.triggers.Trigger;
import org.apache.flink.streaming.api.windowing.triggers.TriggerResult;
import org.apache.flink.streaming.api.windowing.windows.TimeWindow;
import org.apache.flink.table.api.Table;
import org.apache.flink.table.api.bridge.java.StreamTableEnvironment;
import org.apache.flink.util.Collector;
import org.apache.flink.util.OutputTag;

import java.time.Duration;
import java.util.*;

public class DwsTaxiGpsApp {
    public static void main(String[] args) throws Exception{

        StreamExecutionEnvironment env = StreamExecutionEnvironment.getExecutionEnvironment();

        StreamTableEnvironment tableEnvironment = StreamTableEnvironment.create(env);

        env.enableCheckpointing(5000L);

        FlinkCatalog.setHiveCatalog(tableEnvironment);

        Table dwm_table = tableEnvironment.from("dwm_taxi_gps_info_i_rt");

        DataStream<TaxiGpsInfoWidePOJO> dataStream =
                tableEnvironment.toAppendStream(dwm_table, TaxiGpsInfoWidePOJO.class);

        OutputTag<TaxiGpsInfoWidePOJO> nouser_Tag = new OutputTag<TaxiGpsInfoWidePOJO>("no_user"){};
        OutputTag<TaxiGpsInfoWidePOJO> haveuser_Tag = new OutputTag<TaxiGpsInfoWidePOJO>("have_user"){};

        DataStream<TaxiGpsInfoWidePOJO> mapDataStream =dataStream.map(new MapFunction<TaxiGpsInfoWidePOJO, TaxiGpsInfoWidePOJO>() {
            @Override
            public TaxiGpsInfoWidePOJO map(TaxiGpsInfoWidePOJO value) throws Exception {
                boolean bool = !"0".equals(value.getIs_user());
                value.setIs_user_bool(bool);
                return value;
            }
        });

        SingleOutputStreamOperator<TaxiGpsInfoWidePOJO> outTagStream = mapDataStream.process(new ProcessFunction<TaxiGpsInfoWidePOJO, TaxiGpsInfoWidePOJO>() {
            @Override
            public void processElement(TaxiGpsInfoWidePOJO taxiPOJO, Context context, Collector<TaxiGpsInfoWidePOJO> collector) throws Exception {
                if (taxiPOJO.isIs_user_bool()){
                    context.output(haveuser_Tag,taxiPOJO);
                }else{
                    context.output(nouser_Tag,taxiPOJO);
                }
            }
        });

        DataStream<TaxiGpsInfoWidePOJO> haveuser_outputstream =
                outTagStream.getSideOutput(haveuser_Tag);

        DataStream<TaxiGpsInfoWidePOJO> nouser_outputstream =
                outTagStream.getSideOutput(nouser_Tag);

        DataStream<DwsTaxiGpsInfoRangePOJO> partitionStream = haveuser_outputstream
                .assignTimestampsAndWatermarks(new WatermarkStrategy<TaxiGpsInfoWidePOJO>() {
                    @Override
                    public WatermarkGenerator<TaxiGpsInfoWidePOJO> createWatermarkGenerator(WatermarkGeneratorSupplier.Context context) {
                        return new WatermarkGenerator<TaxiGpsInfoWidePOJO>() {
                            long outOfOrderness = 1000L;
                            long currentMaxEventTime = 0L;
                            @Override
                            public void onEvent(TaxiGpsInfoWidePOJO event, long eventTimestamp, WatermarkOutput output) {
                                //求currentMaxEventTime
                                currentMaxEventTime = Math.max(Tools.getDateMills(event.getGps_dataTime()),currentMaxEventTime);
                            }

                            @Override
                            public void onPeriodicEmit(WatermarkOutput output) {
                                //生成WM = currentMaxEventTime - outoforderness
                                System.out.println("Emit WM :" + Tools.getDateMillsToStr(currentMaxEventTime));
                                output.emitWatermark(new Watermark(currentMaxEventTime - outOfOrderness));
                            }
                        };
                    }
                }.withTimestampAssigner(new SerializableTimestampAssigner<TaxiGpsInfoWidePOJO>() {
                    @Override
                    public long extractTimestamp(TaxiGpsInfoWidePOJO element, long recordTimestamp) {
                        return Tools.getDateMills(element.getGps_dataTime());
                    }
                }))
                .keyBy(new KeySelector<TaxiGpsInfoWidePOJO, Object>() {
                    @Override
                    public Object getKey(TaxiGpsInfoWidePOJO value) throws Exception {
                        return value.getTaxi_id();
                    }
                }).window(TumblingEventTimeWindows.of(Time.seconds(600)))
                .trigger(new Trigger<TaxiGpsInfoWidePOJO, TimeWindow>() {
                    @Override
                    public TriggerResult onElement(TaxiGpsInfoWidePOJO taxiPOJO, long l, TimeWindow timeWindow, TriggerContext triggerContext) throws Exception {

                        if(timeWindow.maxTimestamp() <= triggerContext.getCurrentWatermark()){
                            return TriggerResult.FIRE;
                        }else{
                            triggerContext.registerEventTimeTimer(l);
                            return TriggerResult.CONTINUE;
                        }
                    }

                    @Override
                    public TriggerResult onProcessingTime(long l, TimeWindow timeWindow, TriggerContext triggerContext) throws Exception {
                        return TriggerResult.CONTINUE;
                    }

                    @Override
                    public TriggerResult onEventTime(long timestamp, TimeWindow timeWindow, TriggerContext triggerContext) throws Exception {
                        if(timeWindow.maxTimestamp() == timestamp){
                            return TriggerResult.FIRE;
                        }else {
                            return TriggerResult.CONTINUE;
                        }
                    }

                    @Override
                    public void clear(TimeWindow timeWindow, TriggerContext triggerContext) throws Exception {
                        triggerContext.deleteEventTimeTimer(timeWindow.maxTimestamp());
                    }
                })
                .process(new ProcessWindowFunction<TaxiGpsInfoWidePOJO, DwsTaxiGpsInfoRangePOJO, Object, TimeWindow>() {
                    @Override
                    public void process(Object o, Context context, Iterable<TaxiGpsInfoWidePOJO> iterable, Collector<DwsTaxiGpsInfoRangePOJO> collector) throws Exception {
                        TaxiGpsInfoWidePOJO firstPOJO =null;
                        TaxiGpsInfoWidePOJO endPOJO =null;
                        List<TaxiGpsInfoWidePOJO> list =IteratorUtils.toList(iterable.iterator());
                        Collections.sort(list, new Comparator<TaxiGpsInfoWidePOJO>() {
                            @Override
                            public int compare(TaxiGpsInfoWidePOJO taxiPOJO1, TaxiGpsInfoWidePOJO taxiPOJO2) {
                                return taxiPOJO1.getGps_longtitude().compareTo(taxiPOJO2.getGps_longtitude());
                            }
                        });
                        firstPOJO = list.get(0);
                        endPOJO = list.get(list.size()-1);
                        double range =  Tools.getGPSDistance(Double.parseDouble(firstPOJO.getGps_longtitude()),
                                Double.parseDouble(firstPOJO.getGps_latitude()),
                                Double.parseDouble(endPOJO.getGps_longtitude()),
                                Double.parseDouble(endPOJO.getGps_latitude()));
                        collector.collect(new DwsTaxiGpsInfoRangePOJO(firstPOJO.getTaxi_id() , String.valueOf(range), new Date().getTime()));
                    }
                });

        DataStream<DwsTaxiGpsInfoRangePOJO> resultDatastream=  partitionStream.assignTimestampsAndWatermarks(WatermarkStrategy
                .<DwsTaxiGpsInfoRangePOJO>forBoundedOutOfOrderness(Duration.ofMillis(1000L))
        .withTimestampAssigner(new SerializableTimestampAssigner<DwsTaxiGpsInfoRangePOJO>() {
            @Override
            public long extractTimestamp(DwsTaxiGpsInfoRangePOJO element, long recordTimestamp) {
                return element.getProcessTime();
            }
        })).keyBy(new KeySelector<DwsTaxiGpsInfoRangePOJO, Object>() {
            @Override
            public Object getKey(DwsTaxiGpsInfoRangePOJO value) throws Exception {
                return value.getTaxi_id();
            }
        }).window(TumblingEventTimeWindows.of(Time.seconds(10L)))
                .aggregate(new AggregateFunction<DwsTaxiGpsInfoRangePOJO, Double, Double>() {
                    @Override
                    public Double createAccumulator() {
                        return 0.0;
                    }

                    @Override
                    public Double add(DwsTaxiGpsInfoRangePOJO value, Double accumulator) {
                         return  Double.parseDouble(value.getTaxi_range()) + accumulator;
                    }

                    @Override
                    public Double getResult(Double accumulator) {
                        return accumulator;
                    }

                    @Override
                    public Double merge(Double a, Double b) {
                        return a+ b;
                    }
                }, new ProcessWindowFunction<Double, DwsTaxiGpsInfoRangePOJO, Object, TimeWindow>() {
                    @Override
                    public void process(Object taxi_id, Context context, Iterable<Double> iterable, Collector<DwsTaxiGpsInfoRangePOJO> collector) throws Exception {

                        collector.collect(new DwsTaxiGpsInfoRangePOJO(taxi_id.toString() , iterable.iterator().next().toString() ));
                    }
                });

        DataStream dwsStream = resultDatastream.map(new MapFunction<DwsTaxiGpsInfoRangePOJO, Object>() {
            @Override
            public Object map(DwsTaxiGpsInfoRangePOJO value) throws Exception {
                String ts =value.getGps_date_key();
                String partition =value.getGps_date_key();
                value.setTs(ts);
                value.setPartition(partition);
                return value;
            }
        });

        tableEnvironment.createTemporaryView("dws_taxi_gps_info_i_rt_view",dwsStream);

        List<String> sqlList = ReadSQLFile.getSql("dws_taxi_gps_info.sql");

        //写数据入hudi
        tableEnvironment.executeSql(sqlList.get(0));
        tableEnvironment.executeSql(sqlList.get(1));
        tableEnvironment.executeSql(sqlList.get(2));

        env.execute("pro");

    }

}
