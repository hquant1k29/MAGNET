public class GPTCloneBench  {

public IAnimal deserialize (JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException  {
	
    JsonObject jsonObject = json.getAsJsonObject ();
		
    JsonPrimitive jsonPrimitive = jsonObject.getAsJsonPrimitive (CLASSNAME);
		
    String className = jsonPrimitive.getAsString ();
		
    Class<?> klass = null;
		
    try  {
		
        klass = Class.forName (className);
			
    
		} catch (ClassNotFoundException e)  {
		
        System.err.println (e.getMessage ());
			
        throw new JsonParseException (e);
			
    
		}
    return context.deserialize (jsonObject.get (INSTANCE), klass);
		

	}


}