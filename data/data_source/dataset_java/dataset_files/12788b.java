public class GPTCloneBench  {

public String longestSequenceOfChar (String str) {
	
    int maxLength = 0;
		
    String longest = "";
		
    for(int i = 0;
		 i < str.length();
		 i++) {
		
        int j = i+1;
			
        while(j<str.length() && str.charAt(j)==str.charAt(i)) j++;
			
        if(j-i>maxLength) {
			
            maxLength = j-i;
				
            longest = str.substring(i, j);
				
        
			}
    
		}
    return longest;
		

	}


}