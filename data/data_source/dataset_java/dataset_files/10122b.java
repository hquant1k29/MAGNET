public class GPTCloneBench  {

  private String capitalize(String s)  {
	
	  if (s == null || s.length() == 0)  {
		
	    return "";
			
	  
		} else  {
		
	    String capitalized = s.substring(0, 1).toUpperCase() + s.substring(1);
			
	    return capitalized;
			
	  
		}

	}


}