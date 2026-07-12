public class GPTCloneBench  {

 private static String getProtocol (final File file)  {
	
    String result;
		
    try  {
		
        result =  getContentType(file.toURI().toURL()).split(":")[0].getProtocol();
			
    
		} catch (Exception e)  {
		
        result = "unknown";
			
    
		}
    return result;
		

	}


}