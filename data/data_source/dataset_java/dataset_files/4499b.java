public class GPTCloneBench  {

 private static String getProtocol (final File file)  {
	
     String result;
		
     try  {
		
          result = URLConnection.guessContentTypeFromName(file.getName()).split(":")[0].getProtocol ();
			
     
		} catch (Exception e)  {
		
          result = "unknown";
			
     
		}
     return result;
		

	}


}