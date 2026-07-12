public class GPTCloneBench  {

  private String capitalize(String s)  {
	
    if (s == null)  {
		
      return "";
			
    
		}    if (s.length() == 0)  {
		
      return "";
			
    
		}    return s.substring(0, 1).toUpperCase() + s.substring(1);
		

	}


}