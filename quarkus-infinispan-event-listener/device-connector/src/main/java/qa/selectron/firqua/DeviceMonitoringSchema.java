package qa.selectron.firqua;

import org.infinispan.protostream.GeneratedSchema;
import org.infinispan.protostream.annotations.ProtoSchema;
import org.infinispan.protostream.annotations.ProtoSyntax;
import org.infinispan.protostream.types.java.CommonTypes;

@ProtoSchema(syntax = ProtoSyntax.PROTO3, dependsOn = {CommonTypes.class}, includeClasses = {
		DeviceMonitoringItem.class,
		DeviceMonitoringStatus.class
})
public interface DeviceMonitoringSchema extends GeneratedSchema {
}
