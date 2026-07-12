public class GPTCloneBench  {

private static String getProtocol(final File file)  {
	
    String result = "unknown";
		
    try  {
		
        result = file.toURI().toURL().getProtocol();
			
    
		} catch (Exception e)  {
		 
		}
    return result;
		

	}


}