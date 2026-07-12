public class GPTCloneBench  {

public String inputStreamToString (InputStream inputStream) throws IOException  {
	
    try (ByteArrayOutputStream result = new ByteArrayOutputStream ())  {
		
        byte [] buffer = new byte [1024];
			
        int read;
			
        while ((read = inputStream.read (buffer)) != - 1)  {
			
            result.write (buffer, 0, read);
				
        
			}
        return result.toString (UTF_8);
			
    
		}

	}


}