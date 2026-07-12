public class GPTCloneBench  {

 public static int solution (Integer number)  {
	
    String binaryString= Integer.toString (number, 2);
		
    int value = 0;
		
    int currentCount = 0;
		 
    for (int i=0;
		 i<binaryString.length ();
		 i++)  {
		
            if (binaryString.charAt (i) == '1')  {
			
                if (currentCount > value)  {
				
                    value = currentCount;
					 
                
				} 
                currentCount = 0;
				 
            
			} else  {
			
                currentCount++;
				
            
			}
    
		}
    return value;
		 

	}


}