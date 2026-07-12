public class GPTCloneBench  {

private static String getProtocol(final File file)  {
	
    try  {
		
        return file.toURI().toURL().getProtocol();
			
    
		} catch (Exception e)  {
		
        return "unknown";
			
    
		}

	}


}