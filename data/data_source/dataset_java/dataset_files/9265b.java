public class GPTCloneBench  {

private static String getProtocol(File file)  {
	
    String protocol = "unknown";
		
    try  {
		
        protocol = file.toURI().toURL().getProtocol();
			
    
		} catch (Exception ex)  {
		 
		}
    return protocol;
		

	}


}