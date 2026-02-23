package qa.selectron.firqua;

import io.quarkus.smallrye.openapi.OpenApiFilter;
import org.eclipse.microprofile.openapi.OASFactory;
import org.eclipse.microprofile.openapi.OASFilter;
import org.eclipse.microprofile.openapi.models.OpenAPI;
import org.eclipse.microprofile.openapi.models.media.Schema;
import org.eclipse.microprofile.openapi.models.responses.APIResponse;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@OpenApiFilter(OpenApiFilter.RunStage.BUILD)
public class FilterResponsePopulator implements OASFilter {
    private static final Schema baseResponseType;
    private static final List<Schema> baseResponseReference = List.of(OASFactory.createSchema().ref("BaseFilterResponse"));

    static {
        final var longType = OASFactory.createSchema().type(List.of(Schema.SchemaType.NUMBER)).format("int64");
        final var booleanType = OASFactory.createSchema().type(List.of(Schema.SchemaType.BOOLEAN));

        baseResponseType = OASFactory.createSchema()
                .type(List.of(Schema.SchemaType.OBJECT))
                .addProperty("total", longType)
                .addProperty("pageCount", longType)
                .addProperty("hasTotals", booleanType);
    }
    private final Map<String, Schema> holder = new HashMap<>();

    @Override
    public APIResponse filterAPIResponse(APIResponse apiResponse) {
        if (!apiResponse.hasExtension("x-filter-response")) {
            return apiResponse;
        }
        var schemaName = (String) apiResponse.getExtension("x-filter-response");
        apiResponse.removeExtension("x-filter-response");
        apiResponse
                .description("Filtered result")
                .getContent().getMediaTypes().forEach((type, content) -> {
                    final var items = content.getSchema().type(List.of(Schema.SchemaType.ARRAY));
                    items.set("items", Map.of("$ref", items.getRef())).setRef(null);

                    var newSchema = OASFactory.createSchema();
                    newSchema.allOf(baseResponseReference).properties(Map.of("items", items));
                    holder.put(schemaName, newSchema);
                    content.schema(OASFactory.createSchema().ref(schemaName));
                });
        return apiResponse;
    }

    @Override
    public void filterOpenAPI(OpenAPI openAPI) {
        var schemas = new HashMap<>(openAPI.getComponents().getSchemas());

        schemas.put("BaseFilterResponse", baseResponseType);
        schemas.putAll(holder);
        openAPI.getComponents().schemas(schemas);
    }
}
