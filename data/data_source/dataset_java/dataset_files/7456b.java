public class GPTCloneBench  {

public void serialize (Test value, JsonGenerator jgen, SerializerProvider provider) throws IOException, JsonProcessingException  {
	
    jgen.writeStartObject ();
		
    IntStream.range(0, value.getClass().getDeclaredFields().length).forEach(index ->  {
		
        Field field = value.getClass().getDeclaredFields()[index];
			
        field.setAccessible(true);
			
        try  {
			
            jgen.writeObjectField(field.getName(), field.get(value));
				
        
			} catch (IOException | IllegalAccessException e)  {
			
            e.printStackTrace();
				
        
			}
    
		});
		
    jgen.writeObjectField ("extra_field", "whatever_value");
		
    jgen.writeEndObject ();
		

	}


}