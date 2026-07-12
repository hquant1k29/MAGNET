public class GPTCloneBench  {

 public IAnimal deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException  {
	
    JsonObject jsonObject = json.getAsJsonObject();
		
    String className = jsonObject.get(CLASSNAME).getAsString();
		
    Class<?> klass = Class.forName(className);
		
    return context.deserialize(jsonObject.get(INSTANCE), klass);
		

	}


}