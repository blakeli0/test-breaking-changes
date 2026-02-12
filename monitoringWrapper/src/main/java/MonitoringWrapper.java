import com.google.monitoring.v3.TimeSeries;
import com.google.protobuf.Descriptors;

public class MonitoringWrapper {
    public void callClone() {
        TimeSeries.newBuilder().clone();
    }
}
