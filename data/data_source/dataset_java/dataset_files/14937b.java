public class GPTCloneBench  {

 
public static String output (String [] fourLetter, String [] fiveLetter, String [] sixLetter)  {
	
    StringBuilder answer = new StringBuilder();
		
    int count = 0;
		
    while(count < Math.max (Math.max (fourLetter.length, fiveLetter.length), sixLetter.length)) {
		
        if (sixLetter.length > count)  {
			
            answer.append(sixLetter [count]).append(" ");
				
        
			}
        if (fiveLetter.length > count)  {
			
            answer.append(fiveLetter [count]).append(" ");
				
        
			}
        if (fourLetter.length > count)  {
			
            answer.append(fourLetter [count]);
				
        
			}
        answer.append("\n");
			
        count ++;
			
        for (int j = 0;
			 j < count;
			 j ++)  {
			
            answer.append("\t");
				
        
			}
    
		}
    return answer.toString();
		

	}


}