package qa.selectron.scheduler;

public record JobDefinition(String foo) {

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private String foo;

		public JobDefinition build() {
			return new JobDefinition(foo);
		}
	}
}
