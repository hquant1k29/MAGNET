public class GPTCloneBench  {

public IAnimal deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException  {
	
    JsonObject jsonObject = json.getAsJsonObject();
		
    String className = jsonObject.getAsJsonPrimitive("classname").getAsString();
		
    try  {
		
        return context.deserialize(jsonObject.get("instance"), Class.forName(className));
			
    
		} catch (ClassNotFoundException e)  {
		
        e.printStackTrace();
			
        return null;
			
    
		}

	}


}