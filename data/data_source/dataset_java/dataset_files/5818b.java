public class GPTCloneBench  {

static int [] createArray (int size)  {
	
    int [] result = new int [size];
		
    int limit = (size + 1) / 2;
		
    int start = 0, value = 0, idx = 0;
		
    while(idx < size)  {
		
        int i;
			
        for (i = start;
			
        i < start + limit && idx < size;
			 ++ i) result [idx ++] = value;
			
        start = i;
			
        limit = (limit + 1) / 2;
			
        ++ value;
			
    
		}
    return result;
		

	}


}