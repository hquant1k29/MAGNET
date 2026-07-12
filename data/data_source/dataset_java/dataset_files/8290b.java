public class GPTCloneBench  {

public void serialize(final Object data, final JsonGenerator jsonGen, final SerializerProvider serializer) throws IOException {
	
    jsonGen.writeStartObject();
		
    if(this.propertyFilter != null) {
		
        serializedFieldsWithFilter(data, jsonGen, serializer);
			
    
		} else  {
		
        serializedFieldsWithoutFilter(data, jsonGen, serializer);
			
    
		}
    serializerListener.onCompletedSerialization(data, jsonGen);
		
    jsonGen.writeEndObject();
		

	}


}