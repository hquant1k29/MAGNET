public class GPTCloneBench  {

public static void permute (Object [] array)  {
	
    int length = array.length;
		
    for (int i = 0;
		
    i < length;
		 i ++)  {
		
        int r = i + (int) (Math.random () * (length - i));
			
        Object xchange = array[r];
			
        array[r] = array[i];
			
        array[i] = xchange;
			
    
		}

	}


}