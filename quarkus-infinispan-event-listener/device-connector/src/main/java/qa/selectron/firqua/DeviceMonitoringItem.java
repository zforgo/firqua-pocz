package qa.selectron.firqua;

import org.infinispan.protostream.annotations.ProtoFactory;
import org.infinispan.protostream.annotations.ProtoField;

public class DeviceMonitoringItem {

	private final long deviceId;

	private DeviceMonitoringStatus monitoringStatus;

	private Long lastMonitoringTime;
	private Long nextAttemptTime;


	public DeviceMonitoringItem(long deviceId) {
		this.deviceId = deviceId;
		this.nextAttemptTime = System.nanoTime();
	}

	@ProtoFactory
	public DeviceMonitoringItem(long deviceId, DeviceMonitoringStatus monitoringStatus, Long lastMonitoringTime, Long nextAttemptTime) {
		this.deviceId = deviceId;
		this.monitoringStatus = monitoringStatus;
		this.lastMonitoringTime = lastMonitoringTime;
		this.nextAttemptTime = nextAttemptTime;
	}

	@ProtoField(number = 1)
	public long getDeviceId() {
		return deviceId;
	}

	@ProtoField(number = 2)
	public DeviceMonitoringStatus getMonitoringStatus() {
		return monitoringStatus;
	}

	public void setMonitoringStatus(DeviceMonitoringStatus monitoringStatus) {
		this.monitoringStatus = monitoringStatus;
	}

	@ProtoField(number = 3)
	public Long getLastMonitoringTime() {
		return lastMonitoringTime;
	}

	public void setLastMonitoringTime(Long lastMonitoringTime) {
		this.lastMonitoringTime = lastMonitoringTime;
	}

	@ProtoField(4)
	public Long getNextAttemptTime() {
		return nextAttemptTime;
	}

	public void setNextAttemptTime(Long nextAttemptTime) {
		this.nextAttemptTime = nextAttemptTime;
	}
}
