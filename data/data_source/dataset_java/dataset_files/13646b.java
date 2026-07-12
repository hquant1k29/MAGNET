public class GPTCloneBench  {

static int [] createArray (int size)  {
	
    int [] result = new int [size];
		
    int currentValue = 3;
		
    for (int i=0;
		 i<size;
		 i++)  {
		
        result[i] = currentValue;
			
        currentValue *= 3;
			
    
		}
    return result;
		

	}


}