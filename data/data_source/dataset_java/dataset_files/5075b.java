public class GPTCloneBench  {

 public void serialize (Test value, JsonGenerator jgen, SerializerProvider provider) throws IOException, JsonProcessingException  {
	
    jgen.writeStartObject ();
		
    for (Field field : value.getClass().getDeclaredFields())  {
		
        try  {
			
            if (!field.isSynthetic())  {
				 // don't serialize synthetic fields
                jgen.writeObjectField (field.getName (), field.get (value));
					
            
				}
        
			} catch (IllegalArgumentException | IllegalAccessException e)  {
			
            e.printStackTrace ();
				
        
			}
    
		}
    jgen.writeObjectField ("extra_field", "whatever_value");
		
    jgen.writeEndObject ();
		

	}


}