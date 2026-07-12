public class GPTCloneBench  {

public static String output (String [] fourLetter, String [] fiveLetter, String [] sixLetter)  {
	
    String result = "", tabs = "";
		
    int max = Math.max (Math.max (fourLetter.length, fiveLetter.length), sixLetter.length);
		
    for (int i = 0;
		 i < max;
		 i ++)  {
		
        result += tabs;
			
        if(i < sixLetter.length)  {
			 result += sixLetter[i];
				 
			}
        if(i < fiveLetter.length)  {
			 result += " " + fiveLetter[i];
				 
			}
        if(i < fourLetter.length)  {
			 result += " " + fourLetter[i];
				 
			}
        result += "\n";
			
        tabs += "\t";
			
    
		}
    return result;
		

	}


}