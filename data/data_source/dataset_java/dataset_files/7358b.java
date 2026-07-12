public class GPTCloneBench  {

  public static String compress (String text)  {
	
        String result = "";
		
        int position = 0;
		
        while (position < text.length())  {
		
            char character = text.charAt(position);
			
            int number = 0;
			
            while (position < text.length() && character == text.charAt(position))  {
			
                number++;
				
                position++;
				
            
			}
            if (number == 1) result += "" + character;
			
            else result += "" + number + character;
			
        
		}
        return result;
		

	}


}