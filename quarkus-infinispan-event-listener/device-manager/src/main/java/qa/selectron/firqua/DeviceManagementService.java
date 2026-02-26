package qa.selectron.firqua;

import io.quarkus.infinispan.client.Remote;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;
import org.infinispan.client.hotrod.RemoteCache;

import java.util.Map;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
public class DeviceManagementService {

	private final Map<Long, Device> deviceStore = new ConcurrentHashMap<>();

	@Inject
	@Remote("devices")
	@SuppressWarnings("CdiInjectionPointsInspection")
	RemoteCache<Long, Device> deviceCache;


	public CompletionStage<Device> createDevice(CreateDeviceDto dto) {
		var nextId = deviceStore.keySet().stream()
				.max(Long::compareTo)
				.map(prev -> ++prev)
				.orElse(1L);

		var device = new Device();
		device.id = nextId;
		device.name = dto.name;
		device.status = dto.status;
		deviceStore.put(nextId, device);
		return deviceCache
				.putAsync(device.id, device)
				.thenApply(v -> device);
	}

	public void deleteDeviceById(long deviceId) {
		var previous = deviceStore.remove(deviceId);
		if (null == previous) {
			throw new NotFoundException("Device not found by given id: " + deviceId);
		}
		deviceCache.remove(deviceId);
	}
}
