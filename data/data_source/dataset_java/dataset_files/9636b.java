public class GPTCloneBench  {

private String capitalize (String s)  {
	
    char first = s == null || s.length () == 0 ? 
                Character.UNASSIGNED : s.charAt (0);
		
    return Character.isUpperCase (first) ? s : 
            Character.toUpperCase (first) + s.substring (1);
		

	}


}