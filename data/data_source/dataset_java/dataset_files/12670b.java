public class GPTCloneBench  {

public static String output (String [] fourLetter, String [] fiveLetter, String [] sixLetter)  {
	
    StringBuilder answer = new StringBuilder();
		
    for (int i = 0;
		 i < Math.max (Math.max (fourLetter.length, fiveLetter.length), sixLetter.length);
		 i ++)  {
		
        answer.append((sixLetter.length > i) ? sixLetter[i] + " " : "")
              .append((fiveLetter.length > i) ? fiveLetter[i] + " " : "")
              .append((fourLetter.length > i) ? fourLetter[i] : "")
              .append("\n");
			
        for (int j = 0;
			 j <= i;
			 j ++)  {
			
            answer.append("\t");
				
        
			}
    
		}
    return answer.toString();
		

	}


}