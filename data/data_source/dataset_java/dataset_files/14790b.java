public class GPTCloneBench  {

private static char findFirstCharacter(String s) {
	
    char[] arr = s.toCharArray();
		
    for(int i = 0;
		 i < arr.length;
		 i++) {
		
        if(s.indexOf(arr[i]) == s.lastIndexOf(arr[i])) {
			
            return arr[i];
				
        
			}
    
		}
    return '_';
		

	}


}