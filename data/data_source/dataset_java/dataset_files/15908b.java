public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	
    first = first.toLowerCase ();
		
    second = second.toLowerCase ();
		
    int[] counts = new int[26];
		
    if (first.length () != second.length()) 
        return false;
		
    for (int i = 0;
		 i < first.length();
		 i++)  {
		
        counts[first.charAt(i) - 'a']++;
			
        counts[second.charAt(i) - 'a']--;
			
    
		}
    for (int count : counts)  {
		
        //go through each element in array and check if any, other than 0
        if (count != 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}