public class GPTCloneBench  {

static int [] createArray (int size)  {
	
    int [] result = new int [size];
		
    for (int i=0;
		 i<size;
		 i++)  {
		
        result[i] = (i % 2 == 0) ? i : -i;
			
    
		}
    return result;
		

	}


}