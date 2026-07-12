public class GPTCloneBench  {

public String inputStreamToString (InputStream inputStream) throws IOException  {
	
    try (ByteArrayOutputStream result = new ByteArrayOutputStream ())  {
		
        int data;
			
        while ((data = inputStream.read ()) != - 1)  {
			
            result.write (data);
				
        
			}
        return result.toString (UTF_8);
			
    
		}

	}


}