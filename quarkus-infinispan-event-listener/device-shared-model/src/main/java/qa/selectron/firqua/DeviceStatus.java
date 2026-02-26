package qa.selectron.firqua;

import org.infinispan.protostream.annotations.Proto;
import org.infinispan.protostream.annotations.ProtoEnumValue;

@Proto
public enum DeviceStatus {
	@ProtoEnumValue(number = 0)
	ENABLED,
	@ProtoEnumValue(number = 1)
	DISABLED
}
