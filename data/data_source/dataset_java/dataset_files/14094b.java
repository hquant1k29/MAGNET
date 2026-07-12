public class GPTCloneBench  {

public static boolean isAnagram(String firstInput, String secondInput)  {
	
    String first = firstInput.toLowerCase().replaceAll("[\\W]", "");
		
    String second = secondInput.toLowerCase().replaceAll("[\\W]", "");
		
    if(first.length() != second.length()) return false;
		
    while (first.length() > 0)  {
		
        String letter = first.substring(first.length()-1, first.length());
			
        first = first.substring(0, first.length()-1);
			
        if (second.contains(letter))  {
			
            second = second.substring(0, second.indexOf(letter)) + second.substring(second.indexOf(letter)+1, second.length());
				
        
			} else  {
			
            return false;
				
        
			}
    
		}
    return second.length() == 0;
		

	}


}