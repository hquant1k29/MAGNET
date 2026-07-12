public class GPTCloneBench  {

private static String getProtocol(final File file)  {
	
    String protocol = "unknown";
		
    try  {
		
        protocol = file.toURI().toURL().getProtocol();
			
    
		} catch (Exception ignored)  {
		 
		}
    return protocol;
		

	}


}