public class GPTCloneBench  {

private String capitalize (String s)  {
	
    if (s == null || s.length() == 0)  {
		
        return "";
			
    
		} 
    return String.format("%s%s",Character.toUpperCase(s.charAt(0)),s.substring(1));
		

	}


}