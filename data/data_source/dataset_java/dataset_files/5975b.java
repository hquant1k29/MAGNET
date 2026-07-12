public class GPTCloneBench  {

public String inputStreamToString (InputStream inputStream) throws IOException  {
	
    try (ByteArrayOutputStream result = new ByteArrayOutputStream ())  {
		
        int length;
			
        while ((length = inputStream.read ()) != - 1)  {
			
            result.write (length, 0, 1);
				
        
			}
        return result.toString (UTF_8);
			
    
		}

	}


}