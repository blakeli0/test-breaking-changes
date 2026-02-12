Run `mvn clean install` under the root folder, and run the main class `TestBreakingChanges`. Expect errors below

```
Exception in thread "main" java.lang.NoSuchMethodError:
'com.google.monitoring.v3.TimeSeries$Builder com.google.monitoring.v3.TimeSeries$Builder.clone()'
```
