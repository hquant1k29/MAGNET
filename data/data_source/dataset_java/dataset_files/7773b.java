public class GPTCloneBench  {

 public IAnimal deserialize (JsonObject jsonObject, Type typeOfT, JsonDeserializationContext context) throws JsonParseException  {
	
    String className = jsonObject.getAsJsonObject(CLASSNAME).getAsString();
		
    Class<?> klass = null;
		
    try  {
		
        klass = Class.forName (className);
			
    
		} catch (ClassNotFoundException e)  {
		
        e.printStackTrace ();
			
        throw new JsonParseException (e.getMessage ());
			
    
		}
    return context.deserialize (jsonObject.get (INSTANCE), klass);
		

	}


}