package io.github.zforgo.firqua.monitoring;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Request;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import org.jboss.logging.Logger;

@Path("/api/monitoring/alerts")
public class AlertResource {

    private static final Logger LOG = Logger.getLogger(AlertResource.class);

//	@POST
//	public Response foo(@Context HttpHeaders headers, @Context UriInfo uriInfo) {
//		return Response.ok().build();
//	}
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response receive(AlertmanagerPayload payload) {
        LOG.infof("Received alert group: status=%s, alerts=%d", payload.status, payload.alerts.size());

        for (AlertmanagerPayload.Alert alert : payload.alerts) {
            String name = alert.labels != null ? alert.labels.get("alertname") : null;
            String instance = alert.labels != null ? alert.labels.get("instance") : null;
            String severity = alert.labels != null ? alert.labels.get("severity") : null;

            if ("firing".equals(alert.status)) {
                LOG.warnf("[%s] %s — instance=%s severity=%s since=%s fingerprint=%s",
                        alert.status, name, instance, severity, alert.startsAt, alert.fingerprint);
            } else {
                LOG.infof("[%s] %s — instance=%s severity=%s resolved=%s fingerprint=%s",
                        alert.status, name, instance, severity, alert.endsAt, alert.fingerprint);
            }
        }

        return Response.ok().build();
    }
}
