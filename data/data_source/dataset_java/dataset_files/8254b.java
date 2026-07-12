public class GPTCloneBench  {

public void serialize (final Object bean, final JsonGenerator jgen, final SerializerProvider provider) throws IOException, JsonGenerationException  {
	
    jgen.writeStartObject ();
		
    if (_propertyFilterId != null)  {
		
        provider.defaultSerializeFiltered (bean, jgen, provider, _propertyFilterId);
			
    
		} else  {
		
        provider.defaultSerializeValue (bean, jgen);
			
    
		}
    eventHandler.afterSerialization (bean, jgen);
		
    jgen.writeEndObject ();
		

	}


}