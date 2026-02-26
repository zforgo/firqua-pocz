package qa.selectron.firqua;

import io.quarkus.infinispan.client.Remote;
import io.quarkus.logging.Log;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.infinispan.client.hotrod.RemoteCache;
import org.infinispan.client.hotrod.annotation.ClientCacheEntryCreated;
import org.infinispan.client.hotrod.annotation.ClientCacheEntryRemoved;
import org.infinispan.client.hotrod.annotation.ClientListener;
import org.infinispan.client.hotrod.event.ClientCacheEntryCreatedEvent;
import org.infinispan.client.hotrod.event.ClientCacheEntryRemovedEvent;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;

@Singleton
@ClientListener
public class DeviceCacheListener {

	@Inject
	@Remote("devices")
	@SuppressWarnings("CdiInjectionPointsInspection")
	RemoteCache<Long, Device> deviceCache;

	@Inject
	@Remote("device-monitoring-items")
	@SuppressWarnings("CdiInjectionPointsInspection")
	RemoteCache<Long, DeviceMonitoringItem> monitoringCache;


	@ClientCacheEntryCreated
	public void entryCreated(ClientCacheEntryCreatedEvent<Long> event) {
		deviceCache.getAsync(event.getKey())
				.thenAccept(this::handleMonitoring)
				.whenComplete((device, throwable) -> {
					Log.info("Szeva");
				});
	}

	@ClientCacheEntryRemoved
	public void entryRemoved(ClientCacheEntryRemovedEvent<Long> event) {
		monitoringCache.removeAsync(event.getKey())
				.whenComplete((device, throwable) -> {
					Log.infof("Monitoring disabled for item id: %d", event.getKey());
				});
	}

	private void handleMonitoring(Device device) {
		if (device.status == DeviceStatus.ENABLED) {
			var item = new DeviceMonitoringItem(device.id);
			var now =  Instant.now();
			var next = now.plus(Duration.ofSeconds(device.id));
			item.setLastMonitoringTime(now.toEpochMilli());
			item.setLastMonitoringTime(next.toEpochMilli());
			monitoringCache
					.putAsync(device.id, item)
					.thenAccept(CompletableFuture::completedFuture);
		} else {
			monitoringCache.removeAsync(device.id)
					.thenAccept(CompletableFuture::completedFuture);
		}
	}

}
