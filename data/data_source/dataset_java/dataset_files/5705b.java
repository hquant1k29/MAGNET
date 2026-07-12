public class GPTCloneBench  {

public String inputStreamToString (InputStream inputStream) throws IOException  {
	
    ByteArrayOutputStream result = new ByteArrayOutputStream ();
		
    try  {
		
        byte [] buffer = new byte [1024];
			
        int length;
			
        while ((length = inputStream.read (buffer)) != - 1)  {
			
            result.write (buffer, 0, length);
				
        
			}
    
		} finally  {
		
        result.close ();
			
    
		}
    return result.toString (UTF_8);
		

	}


}