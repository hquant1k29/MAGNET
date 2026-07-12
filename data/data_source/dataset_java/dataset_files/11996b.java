public class GPTCloneBench  {

public String longestSequenceOfChar (String str)  {
	
    String maxSeq = "";
		
    String currSeq = "";
		
    for (int i = 0;
		 i < str.length ();
		 i ++)  {
		
        currSeq = String.valueOf(str.charAt (i));
			
        while (i + 1 < str.length () && str.charAt(i) == str.charAt(i + 1)) {
			
            currSeq += str.charAt (i);
				
            i++;
				
        
			}
        if (currSeq.length () > maxSeq.length ()) maxSeq = currSeq;
			
    
		}
    return maxSeq;
		

	}


}