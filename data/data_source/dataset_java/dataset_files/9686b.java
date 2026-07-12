public class GPTCloneBench  {

static int[] createArray(int size)  {
	
    int[] result = new int[size];
		
    int limit = (size + 1) / 2, start = 0, value = 0, idx = 0;
		
    while (idx < size)  {
		
        for (int index = start;
			
             index < start + limit && idx < size;
			 index++)  {
			
            result[idx++] = value;
				
        
			}
        start += limit;
			
        limit = (limit + 1) / 2;
			
        value++;
			
    
		}
    return result;
		

	}


}