public class GPTCloneBench  {

    public static String output(String[] fourLetter, String[] fiveLetter, String[] sixLetter)  {
	
        String answer = "";
		
        int indents = 1;
		
        int maxLength = Math.min(Math.min(fourLetter.length, fiveLetter.length),
                        Math.min(fiveLetter.length, sixLetter.length));
		 
        for (int i = 0;
		 i < maxLength;
		 i++)  {
		
            if (sixLetter.length > i)  {
			
                answer += sixLetter[i];
				
            
			}
            if (fiveLetter.length > i)  {
			
                answer += " " + fiveLetter[i];
				 
            
			}
            if (fourLetter.length > i)  {
			
                answer += " " + fourLetter[i];
				
            
			}
            for (int j = 0;
			 j < indents;
			 j++)  {
			
                answer += "\t";
				
            
			}
            answer += "\n";
			
            indents++;
			
        
		}
        return answer;
		

	}


}