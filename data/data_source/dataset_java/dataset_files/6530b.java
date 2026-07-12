public class GPTCloneBench  {

 public int [] zeroFront (int [] values)  {
	
    if (values == null)  {
		
        return null;
			
    
		}
    
    int posZero = 0;
		
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
        if (values[i] == 0)  {
			
            int temp = values[i];
				
            values[i] = values[posZero];
				
            values[posZero] = temp;
				
            posZero++;
				
        
			}
    
		}
    return values;
		

	}


}