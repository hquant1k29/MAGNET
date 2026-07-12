public class GPTCloneBench  {

public void serialize (Test value, JsonGenerator jgen, SerializerProvider provider) throws IOException, JsonProcessingException  {
	
    jgen.writeStartObject ();
		
    List<Field> fields = Arrays.asList(value.getClass().getDeclaredFields());
		
    fields.forEach(field ->  {
		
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