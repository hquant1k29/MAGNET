public class GPTCloneBench  {

public void serialize (Test value, JsonGenerator jgen, SerializerProvider provider) throws IOException, JsonProcessingException  {
	
    jgen.writeStartObject ();
		
    Class<?> clazz = value.getClass ();
		
    while (clazz != null)  {
		
        Field [] fields = clazz.getDeclaredFields ();
			
        for (Field field : fields)  {
			
            try  {
				
                jgen.writeObjectField (field.getName (), field.get (value));
					
            
				} catch (IllegalArgumentException | IllegalAccessException e)  {
				
                e.printStackTrace ();
					
            
				}
        
			}
        clazz = clazz.getSuperclass ();
			
    
		}
    jgen.writeObjectField ("extra_field", "whatever_value");
		
    jgen.writeEndObject ();
		

	}


}