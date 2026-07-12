public class GPTCloneBench  {

 public int [] zeroFront (int [] arrVal)  {
	
    if (arrVal == null)  {
		
        return null;
			
    
		}
    
    int position = 0;
		
    for (int i = 0;
		 i < arrVal.length;
		 i++)  {
		
        if (arrVal[i] == 0)  {
			
            int temp = arrVal [position];
				
            arrVal [position] = arrVal [i];
				
            arrVal [i] = temp;
				
            position++;
				
        
			}
    
		}
    return arrVal;
		

	}


}