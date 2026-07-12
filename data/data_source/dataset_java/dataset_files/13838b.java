public class GPTCloneBench  {

public String longestSequenceOfChar (String str)  {
	
    String longest = "";
		
    for(int i = 0;
		 i < str.length();
		 i++) {
		
        int j = i;
			
        while(j < str.length() && str.charAt(i) == str.charAt(j)) j++;
			
        String sequence = str.substring(i, j);
			
        if(sequence.length() > longest.length()) longest = sequence;
			
    
		}
    return longest;
		

	}


}