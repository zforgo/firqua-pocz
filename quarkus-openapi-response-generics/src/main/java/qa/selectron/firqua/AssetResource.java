package qa.selectron.firqua;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.extensions.Extension;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;

import java.util.List;

@Path("/assets")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AssetResource {

	@GET
	@APIResponse(responseCode = "200", extensions = @Extension(name = "x-filter-response", value = "AssetFilterResponse"),
			content = @Content(schema = @Schema(implementation = AssetDto.class)))
	public FilterResponse<AssetDto> filter(@QueryParam("filter_Name") String name) {
		return new FilterResponse<>(
				List.of(new AssetDto(1L, "Sample Asset")),
				false,
				null,
				1L
		);
	}

}
