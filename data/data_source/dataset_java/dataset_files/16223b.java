public class GPTCloneBench  {

 public static int solution (Integer number)  {
	
    String binaryString= Integer.toString (number, 2);
		
    int value = 0;
		
    int size = 0;
		
    for (char digit : binaryString.toCharArray()) {
		
        if (digit == '0') {
			
            size++;
				
            value = Math.max (size,value);
				
        
			}
        else {
			
            size = 0;
				
        
			}
    
		}
    return value;
		

	}


}