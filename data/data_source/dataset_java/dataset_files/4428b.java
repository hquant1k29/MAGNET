public class GPTCloneBench  {

 public IAnimal deserialize (JsonObject jsonObject, Type typeOfT, JsonDeserializationContext context) throws JsonParseException  {
	
    JsonPrimitive prim = (JsonPrimitive) jsonObject.get (CLASSNAME);
		
    String className = prim.getAsString ();
		
    Class < ? > klass = null;
		
    try  {
		
        klass = Class.forName (className);
			
    
		} catch (ClassNotFoundException e)  {
		
        e.printStackTrace ();
			
        throw new JsonParseException (e.getMessage ());
			
    
		}
    return context.deserialize (jsonObject.get (INSTANCE), klass);
		

	}


}