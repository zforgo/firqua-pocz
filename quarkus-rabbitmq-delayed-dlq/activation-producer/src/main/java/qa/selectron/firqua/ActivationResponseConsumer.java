package qa.selectron.firqua;

import io.vertx.core.json.JsonObject;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class ActivationResponseConsumer {

	@Incoming("activation-responses")
	public void handleResponse(JsonObject message) {
		var response = message.mapTo(ActivationResponse.class);
		System.out.println("Activation response received: " + response);
	}
}
