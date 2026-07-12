public class GPTCloneBench  {

private String capitalize3 (String s)  {
	
    if (s == null || s.length () == 0)  {
		
        return "";
			
    
		}
    char first = s.charAt (0);
		
    if (Character.isLowerCase (first))  {
		
        return Character.toUpperCase (first) + s.substring (1);
			
    
		} else  {
		
        return s;
			
    
		}

	}


}