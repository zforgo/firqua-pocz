package qa.selectron.scheduler;

public interface Scheduler {

	void scheduleImmediately(JobDefinition definition);

	void scheduleImmediately(Class<? extends ScheduledJob<?>> job);

	void scheduleImmediately(String jobName);


}
