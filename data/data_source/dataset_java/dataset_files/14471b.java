public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	
    first = first.toLowerCase ();
		
    second = second.toLowerCase ();
		
    if (first.length() != second.length())  {
		
        return false;
			
    
		}
    int[] letters = new int[26];
		
    for (int i = 0;
		 i < first.length();
		 i++)  {
		
        letters[first.charAt(i) - 'a']++;
			
        letters[second.charAt(i) - 'a']--;
			
    
		}
    for (int counter : letters)  {
		
        if (counter != 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}