public class GPTCloneBench  {

 private static String getProtocol (final File file)  {
	
    String result;
		
    try  {
		
        result = file.toURI().getPath().getProtocol();
			
    
		} catch (Exception e)  {
		
        result = "unknown";
			
    
		}
    return result;
		

	}


}