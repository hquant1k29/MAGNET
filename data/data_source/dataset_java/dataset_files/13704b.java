public class GPTCloneBench  {

private String capitalize (String s)  {
	
    if (s == null || s.length() == 0)  {
		
      return "";
			
    
		} 
    return s.substring(0, 1).toUpperCase().concat(s.substring(1));
		

	}


}