public class GPTCloneBench  {

public void serialize (Test value, JsonGenerator jgen, SerializerProvider provider) throws IOException, JsonProcessingException  {
	
    jgen.writeStartObject ();
		
    Field [] fields = value.getClass ().getDeclaredFields ();
		
    int len = fields.length;
		
    for (int i=0;
		 i<len;
		 i++)  {
		
        try  {
			
            jgen.writeObjectField (fields[i].getName (), fields[i].get (value));
				
        
			} catch (IllegalArgumentException | IllegalAccessException e)  {
			
            e.printStackTrace ();
				
        
			}
    
		}
    jgen.writeObjectField ("extra_field", "whatever_value");
		
    jgen.writeEndObject ();
		

	}


}