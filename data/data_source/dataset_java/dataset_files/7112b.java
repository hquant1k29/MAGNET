public class GPTCloneBench  {

public void serialize(Object element, JsonGenerator j, SerializerProvider provider) throws IOException  {
	
    j.writeStartObject();
		
    if (this.filterIdentifier != null) {
		
        serializeWhenFilterExists(element, j, provider);
			
    
		} else  {
		
        serializeWhenFilterNotExists(element, j, provider);
			
    
		}
    postSerialization.doAction(element, j);
		
    j.writeEndObject();
		

	}


}