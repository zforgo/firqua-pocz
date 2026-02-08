package qa.selectron.firqua;

import jakarta.inject.Inject;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/activation")
public class ActivationResource {

	@Inject
	ActivationService activationService;

	@POST
	@Produces(MediaType.TEXT_PLAIN)
	public String activate(@QueryParam("portalId") @NotNull @Positive Long portalId) {

		activationService.startActivation(portalId);
		return "Hello from Quarkus REST";
	}
}
