public class GPTCloneBench  {

private static String getProtocol (final File file)  {
	
    String result;
		
    try  {
		
        URL url =  file.toURI ().toURL ();
			
        result = url.getProtocol ();
			
    
		} catch (Exception e)  {
		
        result = "unknown";
			
    
		}
    return result;
		

	}


}