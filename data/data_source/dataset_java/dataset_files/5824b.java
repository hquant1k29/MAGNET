public class GPTCloneBench  {

public static boolean isAnagram (String a, String b)  {
	
    if (a.length() != b.length())  {
		
        return false;
			
    
		}    boolean isAnagram = true;
		
    for (int i = 0;
		
    i < b.length ();
		 i ++)  {
		
        if (! a.contains ("" + b.charAt (i)))  {
			
            isAnagram = false;
				
            break;
				
        
			}
        a = a.replaceFirst ("" + b.charAt (i), "");
			
        b = b.replaceFirst ("" + b.charAt (i), "");
			
    
		}
    
    return isAnagram;
		 

	}


}