public class GPTCloneBench  {

   public IAnimal deserialize (JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException  {
	
    JsonObject jsonObject = json.getAsJsonObject ();
		
    String className = jsonObject.get (CLASSNAME).getAsString ();
		
    Class < ? > klass;
		
    try  {
		
        klass = Class.forName (className);
			
    
		} catch (ClassNotFoundException e)  {
		
        e.printStackTrace ();
			
        throw new JsonParseException (e.getMessage ());
			
    
		}
    return context.deserialize (jsonObject.get (INSTANCE), klass);
		

	}


}