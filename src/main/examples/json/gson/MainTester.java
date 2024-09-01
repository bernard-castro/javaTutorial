package json.gson;


import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class MainTester {

	private Gson gson = new Gson();

	public String convertToJson(GenericPayload genericPayload) {
		return gson.toJson(genericPayload);
	}

    public String getValue(String jsonString, String fieldName) {
        JsonObject jsonObject = gson.fromJson(jsonString, JsonObject.class);
        JsonElement jsonElement = jsonObject.get(fieldName);
        return jsonElement.getAsString();
    }

	public static void main(String[] args) {
		MainTester main = new MainTester();

		CreatePayload createPayload = new CreatePayload("productReferenceId1234", "12334", "Router", "12354", "Test Router", ResourceStatus.ACTIVE);
		String jsonString = main.convertToJson(createPayload);
		System.out.println("jsonString: " + jsonString);
		String value = main.getValue(jsonString, "productReferenceId");
		System.out.println("value: " + value);
		value = main.getValue(jsonString, "product");
		System.out.println("value: " + value);

	}

}
