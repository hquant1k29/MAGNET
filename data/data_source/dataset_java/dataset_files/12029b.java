public class GPTCloneBench  {

private String capitalize (String s)  {
	
    if (s == null || s.trim().isEmpty())  {
		
        return "";
			
    
		}
    return s.substring (0, 1).toUpperCase() + s.substring (1);
		

	}


}