public class GPTCloneBench  {

    public static String output(String[] fourLetter, String[] fiveLetter, String[] sixLetter)  {
	
        StringBuilder sb = new StringBuilder();
		
        int tabCount = 1;
		
        int maxLength = Math.max (Math.max (fourLetter.length, fiveLetter.length), sixLetter.length);
		
        for (int i = 0;
		 i < maxLength;
		 i++)  {
		
            if (sixLetter.length > i)  {
			
                sb.append (sixLetter[i]);
				
            
			}
            if (fiveLetter.length > i)  {
			
                sb.append (" ");
				
                sb.append (fiveLetter[i]);
				
            
			}
            if (fourLetter.length > i)  {
			
                sb.append (" ");
				
                sb.append (fourLetter[i]);
				
            
			}
            for (int j = 0;
			 j < tabCount;
			 j++)  {
			
                sb.append ("\t");
				
            
			}
            tabCount++;
			
            sb.append ("\n");
			
        
		}
        return sb.toString();
		

	}


}