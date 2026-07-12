public class GPTCloneBench  {

private String capitalize (String s)  {
	
    if (s == null || s.length () == 0)  {
		
        return "";
			
    
		}
    
    char first;
		
    if (Character.isUpperCase (first = s.charAt (0)))  {
		
        return s;
			
    
		} else  {
		
        return Character.toUpperCase (first) + s.substring (1);
			
    
		}

	}


}