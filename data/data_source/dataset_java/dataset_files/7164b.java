public class GPTCloneBench  {

 public int [] zeroFront (int [] data)  {
	
    if (data == null)  {
		
        return null;
			
    
		}
    
    int zeroPos = 0;
		
    for (int i = 0;
		 i < data.length;
		 i++)  {
		
        if (data[i] == 0)  {
			
            int tmp = data[zeroPos];
				
            data[zeroPos] = data[i];
				
            data[i] = tmp;
				
            zeroPos++;
				
        
			}
    
		}
    return data;
		

	}


}