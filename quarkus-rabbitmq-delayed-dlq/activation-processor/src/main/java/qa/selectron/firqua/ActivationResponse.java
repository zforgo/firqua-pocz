package qa.selectron.firqua;

public record ActivationResponse(Long portalId, Long requestTimestamp, Long activationTimestamp,
								 ActivationState state) {
	public ActivationResponse(ActivationRequest request, ActivationState state) {
		this(request.portalId(), request.requestTimestamp(), System.nanoTime(), state);
	}

	public static ActivationResponse finished(ActivationRequest request) {
		return new ActivationResponse(request, ActivationState.FINISHED);
	}

	public static ActivationResponse delayed(ActivationRequest request) {
		return new ActivationResponse(request.portalId(), request.requestTimestamp(), null, ActivationState.DELAYED);
	}
}
