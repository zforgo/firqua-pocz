package qa.selectron.firqua;

import io.quarkus.logging.Log;
import io.quarkus.runtime.StartupEvent;
import io.vertx.core.Vertx;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Singleton
public class SampleScheduler {

	@Inject
	Vertx vertx;

	public void initialize(@Observes StartupEvent event) {
		vertx.setPeriodic(3000L, 5000L, l -> {
			Log.infof("Valami van %d", l);
		});
	}
}
