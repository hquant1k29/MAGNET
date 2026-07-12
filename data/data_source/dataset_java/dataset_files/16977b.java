public class GPTCloneBench  {

public String longestSequenceOfChar (String str)  {
	
    String maxSeq = "";
		
    int maxCount = 0;
		
    for (int i = 0;
		 i < str.length ();
		 i ++)  {
		
        int count = 1;
			
        while (i + 1 < str.length () && str.charAt(i) == str.charAt(i + 1)) {
			
            count++;
				
            i++;
				
        
			}
        if (count > maxCount)  {
			
            maxCount = count;
				
            maxSeq = str.substring(i - count + 1, i + 1);
				
        
			}
    
		}
    return maxSeq;
		

	}


}