package io.github.zforgo.firqua.monitoring;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AlertmanagerPayload {

    public String status;
    public List<Alert> alerts;
    public Map<String, String> groupLabels;
    public Map<String, String> commonLabels;
    public Map<String, String> commonAnnotations;
    public String externalURL;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Alert {
        public String status;
        public Map<String, String> labels;
        public Map<String, String> annotations;
        public Instant startsAt;
        public Instant endsAt;
        public String fingerprint;
    }
}
