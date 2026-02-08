package qa.selectron.firqua;

import io.smallrye.mutiny.Uni;
import io.smallrye.mutiny.infrastructure.Infrastructure;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

import java.time.Duration;
import java.util.ConcurrentModificationException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
public class ActivationService {

	private final Map<Long, ActivationRequest> messages = new ConcurrentHashMap<>();

	@Channel("activation-responses")
	Emitter<ActivationResponse> emitter;

	void startActivation(ActivationRequest request) {
		if (messages.containsKey(request.portalId())) {
			emitter.send(ActivationResponse.delayed(request));
			throw new ConcurrentModificationException(String.format("Portal %d has an ongoing activation process", request.portalId()));
		}
		Uni.createFrom().item(request)
				.invoke(req -> messages.put(req.portalId(), req))
				.onItem().delayIt().by(Duration.ofSeconds(5))
				.emitOn(Infrastructure.getDefaultExecutor())
				.invoke(req -> messages.remove(req.portalId()))
				.map(ActivationResponse::finished)
				.subscribe().with(message -> emitter.send(message));

	}
}
/*
		return Uni.createFrom().item(request)
				.invoke(req -> messages.put(req.portalId(), req))
				.onItem().delayIt().by(Duration.ofSeconds(5))
				.emitOn(Infrastructure.getDefaultExecutor())
				.invoke(req -> messages.remove(req.portalId()))
				.map(ActivationResponse::finished);

new ConcurrentModificationException(String.format("Portal %d has an ongoing activation process", request.portalId()))
 //		if (messages.containsKey(request.portalId())) {
//			Log.warnf("Pending activation request received: %s", request.portalId());
//			message.nack(new ConcurrentModificationException(String.format("Portal %d has an ongoing activation process", request.portalId())));
//			return Uni.createFrom().item(ActivationResponse.delayed(request));
//		}
//		message.ack();
//		return Uni.createFrom().nullItem();

 */
