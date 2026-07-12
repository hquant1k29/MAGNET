public class GPTCloneBench  {

private String capitalize (String s)  {
	
    if (s == null || s.length() == 0)  {
		
      return "";
			
    
		} 
    char[] chars = s.toCharArray();
		
    chars[0] = Character.toUpperCase(chars[0]);
		
    return String.valueOf(chars);
		

	}


}