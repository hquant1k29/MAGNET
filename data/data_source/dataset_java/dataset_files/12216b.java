public class GPTCloneBench  {

public static boolean contains(String a, String b)  {
	
    for (char c : b.toCharArray())  {
		
        if (!a.contains(String.valueOf(c)))  {
			
            return false;
				
        
			}
        a = a.replaceFirst(String.valueOf(c), "");
			
    
		}
    return true;
		

	}


}