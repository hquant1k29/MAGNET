public class GPTCloneBench  {

 public static String compress (String text)  {
	
        String result = "";
		
        int pos = 0;
		
        while (pos < text.length())  {
		
            char runChar = text.charAt (pos);
			
            int runLength = 1;
			
            pos++;
			
            while (pos < text.length() && text.charAt (pos) == runChar)  {
			
                runLength++;
				
                pos++;
				
            
			}
            if (runLength == 1) result += "" + runChar;
			
            else result += "" + runLength + runChar;
			
        
		}
        return result;
		

	}


}