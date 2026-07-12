public class GPTCloneBench  {

public void serialize (Test value, JsonGenerator jgen, SerializerProvider provider) throws IOException, JsonProcessingException  {
	
    jgen.writeStartObject ();
		
    for (Field field : value.getClass().getDeclaredFields())  {
		
        Optional.of(field).ifPresent(f ->  {
			
            f.setAccessible(true);
				
            try  {
				
                jgen.writeObjectField(f.getName(), f.get(value));
					
            
				} catch (IOException | IllegalAccessException e)  {
				
                e.printStackTrace();
					
            
				}
        
			});
			
    
		}
    jgen.writeObjectField ("extra_field", "whatever_value");
		
    jgen.writeEndObject ();
		

	}


}