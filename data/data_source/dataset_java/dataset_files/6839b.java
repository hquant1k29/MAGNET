public class GPTCloneBench  {

private static String getProtocol(final File file)  {
	
    String protocolType = "unknown";
		
    try  {
		
        protocolType = file.toURI().toURL().getProtocol();
			
    
		} catch (Exception e)  {
		 
		}
    return protocolType;
		

	}

}