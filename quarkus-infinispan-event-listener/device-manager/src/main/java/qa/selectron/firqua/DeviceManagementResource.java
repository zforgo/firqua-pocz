package qa.selectron.firqua;

import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.concurrent.CompletionStage;

@Path("/devices")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class DeviceManagementResource {

	@Inject
	DeviceManagementService service;

	@POST
	public CompletionStage<Response> createDevice(CreateDeviceDto dto) {
		return service.createDevice(dto)
				.thenApply(v -> Response.status(Response.Status.CREATED).entity(v).build());
//		return Uni.createFrom()
//				.completionStage(service.createDevice(dto))
//				.onItem().invoke(device -> System.out.println("found device: " + device))
//				.onItem().transform(resp -> Response.ok(resp).build());
//		return service.createDevice(dto)
//
//				.thenAcc(device -> Response.status(Response.Status.CREATED).entity(device).build());
	}

	@DELETE
	@Path("/{id}")
	public void deleteDevice(@PathParam("id") long id) {
		service.deleteDeviceById(id);
	}
}
