public class GPTCloneBench  {

static boolean isAnagram(String str1, String str2)  {
	 
  
        int[] count = new int[256];
		        for(char c : str1.toCharArray()) {
		
            count[c]++;
			
        
		}        for(char c : str2.toCharArray()) {
		
            count[c]--;
			
        
		}        for(int i=0;
		 i<256;
		 i++) {
		
            if(count[i] != 0) {
			
                return false;
				
            
			}
        
		}        return true;
		

	}


}