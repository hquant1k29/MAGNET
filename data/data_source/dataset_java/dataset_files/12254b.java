public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	
    first = first.toLowerCase ();
		
    second = second.toLowerCase ();
		
    if (first.length() != second.length())  {
		
        return false;
			
    
		}
    int[] counts = new int[26];
		
    for (int i = 0;
		 i < first.length();
		 i++)  {
		
        counts[first.charAt(i) - 'a']++;
			
        counts[second.charAt(i) - 'a']--;
			
    
		}
    for (int i = 0;
		 i < counts.length;
		 i++)  {
		
        if (counts[i] != 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}