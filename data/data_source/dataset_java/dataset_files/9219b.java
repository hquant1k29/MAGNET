public class GPTCloneBench  {

 public IAnimal deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException  {
	
    JsonObject jsonObject = json.getAsJsonObject();
		
    JsonPrimitive prim = jsonObject.get(CLASSNAME).getAsJsonPrimitive();
		
    Class<?> klass;
		
    try  {
		
        klass = Class.forName(prim.getAsString());
			
    
		} catch (ClassNotFoundException e)  {
		
        e.printStackTrace();
			
        throw new JsonParseException(e.getMessage());
			
    
		}
    return context.deserialize(jsonObject.get(INSTANCE), klass);
		

	}


}