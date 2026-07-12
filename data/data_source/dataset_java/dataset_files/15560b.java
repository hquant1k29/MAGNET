public class GPTCloneBench  {

// Implementation 6
public static boolean isAnagram6(String first, String second)  {
	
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
    for (int i : counts)  {
		
        if (i != 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}