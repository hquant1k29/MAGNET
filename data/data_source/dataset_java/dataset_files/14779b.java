public class GPTCloneBench  {

public IAnimal deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException  {
	
    JsonObject jsonObject = json.getAsJsonObject();
		
    String className = jsonObject.get("classname").getAsString();
		
    Class<?> classtype = Class.forName(className);
		
    return context.deserialize(jsonObject.get("instance"), classtype);
		

	}


}