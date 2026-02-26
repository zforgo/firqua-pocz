package qa.selectron.firqua;

import org.infinispan.protostream.annotations.Proto;

@Proto
public class Device {
	public Long id;
	public String name;
	public DeviceStatus status;
}
