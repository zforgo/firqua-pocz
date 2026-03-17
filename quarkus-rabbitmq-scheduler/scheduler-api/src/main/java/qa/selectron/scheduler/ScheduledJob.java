package qa.selectron.scheduler;

import java.time.Duration;

public interface ScheduledJob<T> {

	void process(T t);

	default Duration waitIntervalAfterFail(int failCount, T argument, Throwable failCause) {
		return null;
	}
}
