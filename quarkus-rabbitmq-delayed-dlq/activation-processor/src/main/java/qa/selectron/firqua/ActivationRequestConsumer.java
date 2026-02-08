package qa.selectron.firqua;

import io.quarkus.logging.Log;
import io.vertx.core.json.JsonObject;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.reactive.messaging.Message;

import java.util.ConcurrentModificationException;
import java.util.concurrent.CompletionStage;

@ApplicationScoped
public class ActivationRequestConsumer {

	@Inject
	ActivationService activationService;

	@Incoming("activation-requests")
	public CompletionStage<Void> handleActivation(Message<JsonObject> message) {
		var payload = message.getPayload();
		var request = payload.mapTo(ActivationRequest.class);
		Log.infof("Activation request received: %s", request);
		try {
			activationService.startActivation(request);
			return message.ack();
		} catch (ConcurrentModificationException e) {
			return message.nack(e);
		}
	}

}
