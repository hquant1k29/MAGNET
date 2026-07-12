public class GPTCloneBench  {

  public static String compress (String text)  {
	
        String result = "";
		
        int curr = 0;
		
        while (curr < text.length())  {
		
            char letter = text.charAt(curr);
			
            int occur = 0;
			
            while (curr < text.length() && letter == text.charAt(curr))  {
			
                occur++;
				
                curr++;
				
            
			}
            if (occur == 1) result += "" + letter;
			
            else result += "" + occur + letter;
			
        
		}
        return result;
		

	}


}