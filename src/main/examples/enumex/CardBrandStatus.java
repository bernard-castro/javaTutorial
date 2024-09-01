package enumex;

public enum CardBrandStatus {

	DRAFT("DRAFT", "New Brand in Draft Mode.") {public String toString() {return "DRAFT";}}, 
	ACTIVATED("ACTIVATED", "Activated Brand") {public String toString() {return "ACTIVATED";}}, 
	SUSPENDED("SUSPENDED", "Suspended Brand") {public String toString() {return "SUSPENDED";}};

	private String statusCode;
	private String description;

	private CardBrandStatus(String statusCode, String description) {
		this.statusCode = statusCode;
		this.description = description;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public String getDescription() {
		return description;
	}
}
