public class GPTCloneBench  {

private String capitalize (String s)  {
	   
    if (s == null || s.equals(""))  {
		
        return "";
			
    
		}
    return Character.toUpperCase (s.charAt (0)) + s.substring (1);
		

	}


}