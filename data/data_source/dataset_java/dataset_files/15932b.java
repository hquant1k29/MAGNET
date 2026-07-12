public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	
    if (first.length () != second.length ())
        return false;
		
    int[] count = new int[26];
		
    first = first.toLowerCase ();
		
    second = second.toLowerCase ();
		
    for (int i = 0;
		 i < first.length ();
		 i++)  {
		
        count[first.charAt(i) - 'a']++;
			
        count[second.charAt(i) - 'a']--;
			
    
		}
    for (int num : count)  {
		
        // go through each element in array and check if any, other than 0
        if (num != 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}