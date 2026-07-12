public class GPTCloneBench  {

public void serialize (final Object bean, final JsonGenerator jgen, final SerializerProvider provider) throws IOException, JsonGenerationException  {
	
    jgen.writeStartObject ();
		
    if (_propertyFilterId == null)  {
		
        serializeFields (bean, jgen, provider);
			
    
		} else  {
		
        serializeFieldsFiltered (bean, jgen, provider);
			
    
		}
    serializerListener.postSerialization (bean, jgen);
		
    jgen.writeEndObject ();
		

	}


}