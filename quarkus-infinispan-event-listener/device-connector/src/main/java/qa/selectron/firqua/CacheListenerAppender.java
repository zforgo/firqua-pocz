package qa.selectron.firqua;

import io.quarkus.infinispan.client.Remote;
import io.quarkus.logging.Log;
import io.quarkus.runtime.ShutdownEvent;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.infinispan.client.hotrod.RemoteCache;
import org.infinispan.commons.api.query.ContinuousQuery;
import org.infinispan.commons.api.query.ContinuousQueryListener;
import org.infinispan.commons.api.query.Query;

@Singleton
public class CacheListenerAppender {
	@Inject
	DeviceCacheListener deviceCacheListener;

	@Inject
	@Remote("devices")
	@SuppressWarnings("CdiInjectionPointsInspection")
	RemoteCache<Long, Device> deviceCache;

	@Inject
	@Remote("device-monitoring-items")
	@SuppressWarnings("CdiInjectionPointsInspection")
	RemoteCache<Long, DeviceMonitoringItem> monitoringCache;

	void appendListeners(@Observes StartupEvent event) {
		deviceCache.addClientListener(deviceCacheListener);

//		Query<DeviceMonitoringItem> query = monitoringCache.query("FROM DeviceMonitoringItem i where (i.lastMonitoringTime + :timeSpan) > i.nextAttemptTime");
//
//		// Set the parameter value
//		query.setParameter("timeSpan",5_000L);
//
//		// Create the continuous query
//		ContinuousQuery<Long, DeviceMonitoringItem> continuousQuery = monitoringCache.continuousQuery();
//
//		// Create the continuous query listener.
//		var listener =
//				new ContinuousQueryListener<Long, DeviceMonitoringItem>() {
//					// This method will be executed every time new items that correspond with the query arrive
//					@Override
//					public void resultJoining(Long key, DeviceMonitoringItem item) {
//						System.out.printf("@%d should be pinged!%n", item.getDeviceId());
//					}
//				};
//
//		// And the listener corresponding the query to the continuous query
//		continuousQuery.addContinuousQueryListener(query, listener);
	}

	void removeListeners(@Observes ShutdownEvent event) {
		deviceCache.removeClientListener(deviceCacheListener);
	}
}
