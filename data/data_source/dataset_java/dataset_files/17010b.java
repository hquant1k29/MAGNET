public class GPTCloneBench  {

 private String capitalize(String s)  {
	
	  if (s == null || s.length() == 0)  {
		
	    return "";
			
	  
		}	  char upperChar = Character.toUpperCase(s.charAt(0));
		
	  return upperChar + s.substring(1, s.length());
		

	}


}