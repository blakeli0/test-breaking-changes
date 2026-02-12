import com.google.monitoring.v3.TimeSeries;

public class TestBreakingChanges {
    public static void main(String[] args) {
        new MonitoringWrapper().callClone();
    }
}
