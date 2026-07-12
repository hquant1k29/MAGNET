public class GPTCloneBench  {

public static boolean contains(String a, String b)  {
	
    for (int i = 0;
		 i < b.length();
		 i++)  {
		
        if (!a.contains(""+b.charAt(i))) return false;
			
    
		}
    return true;
		

	}


}