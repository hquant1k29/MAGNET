public class GPTCloneBench  {

private static String getProtocol(File file)  {
	
    try  {
		
        return file.toURI().toURL().getProtocol();
			
    
		} catch (Exception ex)  {
		
        return "unknown";
			
    
		}

	}


}