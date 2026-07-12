public class GPTCloneBench  {

public IAnimal deserialize (JsonElement json, String className, JsonDeserializationContext context) throws ClassNotFoundException, JsonParseException  {
	
    JsonObject jsonObject = json.getAsJsonObject ();
		
    JsonPrimitive prim = (JsonPrimitive) jsonObject.get (className);
		
    className = prim.getAsString ();
		
    Class < ? > klass = Class.forName (className);
		
    return context.deserialize (jsonObject.get (INSTANCE), klass);
		

	}


}