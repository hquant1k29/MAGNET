public class GPTCloneBench  {

private String capitalize (String s)  {
	
    if (s == null || s.length() < 1)  {
		
        return "";
			
    
		} 
    return new StringBuilder(s.length()).append(Character.toUpperCase(s.charAt(0))).append(s.substring(1)).toString();
		

	}


}