package qa.selectron.firqua;

public record ActivationRequest(Long portalId, Long requestTimestamp) {
	public ActivationRequest(Long portalId) {
		this(portalId, System.nanoTime());
	}
}
