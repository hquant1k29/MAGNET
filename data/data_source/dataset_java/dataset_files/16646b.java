public class GPTCloneBench  {

private static String getProtocol(final File file)  {
	
    try  {
		
        return String.valueOf(file.toURI().toURL().getProtocol());
			
    
		} catch (Exception e)  {
		
        return "unknown";
			
    
		}

	}


}