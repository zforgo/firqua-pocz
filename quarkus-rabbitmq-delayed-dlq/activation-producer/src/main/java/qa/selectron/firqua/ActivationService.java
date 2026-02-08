package qa.selectron.firqua;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

@ApplicationScoped
public class ActivationService {

	@Channel("activation-requests")
	Emitter<ActivationRequest> emitter;

	public void startActivation(@NotNull @Positive Long portalId) {
		emitter.send(new ActivationRequest(portalId));
	}
}
