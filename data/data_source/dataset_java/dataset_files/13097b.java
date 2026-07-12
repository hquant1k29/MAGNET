public class GPTCloneBench  {

 public static int solution (Integer number)  {
	
    String binaryString= Integer.toString (number, 2);
		
    int value = 0;
		 
    int temp = 0;
		 
    for (int i=1;
		 i<binaryString.length ();
		 i++)  {
		
            if (binaryString.charAt (i) == '0') 
                temp++;
			
            else  {
			 
                if (temp > value)  {
				
                    value = temp;
					 
                
				} 
                temp = 0;
				 
            
			}
    
		}
    return value;
		 

	}


}