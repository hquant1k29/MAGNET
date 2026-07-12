public class GPTCloneBench  {

 private String capitalize(String s)  {
	
	  if (s == null || s.equals(""))  {
		
	    return s;
			
	  
		}	  char[] chars = s.toCharArray();
		
	  chars[0] = Character.toUpperCase(chars[0]);
			  return new String(chars);
		

	}


}