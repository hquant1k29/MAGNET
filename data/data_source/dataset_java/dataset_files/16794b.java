public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	
    first = first.toLowerCase();
		
    second = second.toLowerCase();
		
    if (first.length() != second.length())  {
		
        return false;
			
    
		}
    int[] occurrences = new int[26];
		
    for (int i = 0;
		 i < first.length();
		 i++)  {
		
        occurrences[first.charAt(i) - 'a']++;
			
        occurrences[second.charAt(i) - 'a']--;
			
    
		}
    for (int difference : occurrences)  {
		
        if (difference != 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}