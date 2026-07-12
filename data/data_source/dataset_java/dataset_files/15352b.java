public class GPTCloneBench  {

public static boolean contains(String a, String b) {
	
    for (char c : b.toCharArray())  {
		
        if (!a.contains(String.valueOf(c)))  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}