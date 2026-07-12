public class GPTCloneBench  {

private static String getProtocol (final File file)  {
	
    String result;
		
    try  {
		
        result = file.toURI ().toURL ().getProtocol ();
			
    
		} catch (MalformedURLException e)  {
		
        result = "unknown";
			
    
		} catch (URISyntaxException e)  {
		
        result = "unknown";
			
    
		}
    return result;
		

	}


}