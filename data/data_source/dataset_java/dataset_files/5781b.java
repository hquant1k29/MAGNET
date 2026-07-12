public class GPTCloneBench  {

private static String getProtocol (final File file)  {
	
    String result;
		
    try  {
		
        URL url = file.toURI ().toURL ();
			
        Protocol protocol = url.getProtocol ();
			
        result = protocol.toString ();
			
    
		} catch (Exception e)  {
		
        result = "unknown";
			
    
		}
    return result;
		

	}


}