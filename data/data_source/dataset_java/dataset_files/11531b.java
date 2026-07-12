public class GPTCloneBench  {

 public static int solution (Integer number)  {
	
    String binary = Integer.toBinaryString (number);
		
    String longestGap = "";
		
    String currentGap = "";
		
    for (int i = 0;
		 i < binary.length();
		 i++)  {
		
        if (binary.charAt(i) == '1')  {
			
            if (longestGap.length() < currentGap.length())  {
				
                longestGap = currentGap;
					
            
				}
            currentGap = "";
				
        
			}
        else  {
			
            currentGap += "0";
				
        
			}
    
		}
    return longestGap.length();
		

	}


}