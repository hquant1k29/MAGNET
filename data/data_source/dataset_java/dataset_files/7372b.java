public class GPTCloneBench  {

    public static String output (String[] fourLetter, String[] fiveLetter, String[] sixLetter)  {
	
        String answer = "";
		
        int indentLeveL = 1;
		
        int maxLength = Math.max(Math.max(fourLetter.length, fiveLetter.length), sixLetter.length);
		
        for (int i = 0;
		 i < maxLength;
		 i++) {
		  
            if (sixLetter.length > i)  {
			
                answer += sixLetter[i] + " ";
				 
            
			}
            if (fiveLetter.length > i)  {
			
                answer += fiveLetter[i] + " ";
				
            
			}
            if (fourLetter.length > i)  {
			
                answer += fourLetter[i] + " ";
				
            
			}
            for(int j = 0;
			 j < indentLeveL;
			 j++) {
			
                answer += "\t";
				 
            
			}
            indentLeveL++;
			
            answer += "\n";
			
        
		}
        return answer;
		

	}


}