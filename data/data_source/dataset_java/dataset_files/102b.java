public class GPTCloneBench  {

public String inputStreamToString (InputStream inputStream) throws IOException  {
	
    try (ByteArrayOutputStream result = new ByteArrayOutputStream ())  {
		
        byte [] buffer = new byte [1024];
			
        int bytesRead;
			
        while ((bytesRead = inputStream.read (buffer)) != - 1)  {
			
            result.write (buffer, 0, bytesRead);
				
        
			}
        return result.toString (UTF_8);
			
    
		}

	}


}