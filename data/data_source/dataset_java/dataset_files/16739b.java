public class GPTCloneBench  {

 public static boolean contains(String a, String b)  {
	
    if (a.length() != b.length())
        return false;
		
 
    int[] aChars = new int[256];
		
    int[] bChars = new int[256];
		
 
    for (int i = 0;
		 i < a.length();
		 i++)  {
		
        aChars[a.charAt(i)]++;
			
        bChars[b.charAt(i)]++;
			
    
		}
 
    for (int i = 0;
		 i < 256;
		 i++)
        if (aChars[i] != bChars[i])
            return false;
		
 
    return true;
		

	}


}