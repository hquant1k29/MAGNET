public class GPTCloneBench  {

  private static String getProtocol (final File file)  {
	
     String result;
		
     try  {
		
          result = file.toURI ().toURL ().openConnection().getURL().getProtocol ();
			
     
		} catch (Exception e)  {
		
          result = "unknown";
			
     
		}
     return result;
		

	}


}