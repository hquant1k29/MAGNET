public class GPTCloneBench  {

 private static String getProtocol (final File file)  {
	
    String result;
		
    try  {
		
        result = file.toURI().toURL().openConnection().getInputStream().getHeaderField("Content-Type").getProtocol();
			
    
		} catch (Exception e)  {
		
        result = "unknown";
			
    
		}
    return result;
		

	}


}