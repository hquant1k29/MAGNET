public class GPTCloneBench  {

  public static boolean isAnagram (String first, String second)  {
	
    first = first.toLowerCase ();
		
    second = second.toLowerCase ();
		
    int[] firstArray = new int[26];
		
    int[] secondArray = new int[26];
		
 
    // process each character in the strings by adding them to their respective arrays
    for(int i=0;
		 i<first.length();
		 i++) {
		
        firstArray[first.charAt(i) - 'a']++;
			
        secondArray[second.charAt(i) - 'a']++;
			
    
		}
 
    // check if the contents of the two array are exactly the same
    for(int i=0;
		 i<26;
		 i++) {
		
        if(firstArray[i] != secondArray[i]) {
			
            return false;
				
        
			}
    
		}
 
    return true;
		

	}


}