public class GPTCloneBench  {

public static boolean isAnagram (String p, String q)  {
	
    if (p.length() != q.length())  {
		
        return false;
			
    
		}    int countAnagrams = 0;
		
    for (int i = 0;
		
    i < q.length ();
		 i ++)  {
		
        if (p.contains ("" + q.charAt (i)))  {
			
            countAnagrams++;
				
            p = p.replaceFirst ("" + q.charAt (i), "");
				
            q = q.replaceFirst ("" + q.charAt (i), "");
				
        
			} 
    
		}
    
    return countAnagrams == q.length();
		 

	}


}