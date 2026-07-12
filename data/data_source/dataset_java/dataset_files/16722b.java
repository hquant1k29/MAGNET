public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	
    first = first.toLowerCase ();
		
    second = second.toLowerCase ();
		
    if (first.length () != second.length())
        return false;
		
    int[] count = new int[26];
		
    for (int i = 0;
		 i < first.length();
		 i++)  {
		
        count[first.charAt(i) - 'a']++;
			
        count[second.charAt(i) - 'a']--;
			
    
		}
    for (int j=0;
		 j<26;
		 j++)  {
		
        if(count[j]!=0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}