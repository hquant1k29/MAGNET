public class GPTCloneBench  {

public static void shuffle (int [] array)  {
	
    if (random == null) random = new Random ();
		
    int count = array.length;
		
    for (int i = count;
		
    i > 1;
		 i --)  {
		
        int j = random.nextInt (i);
			
        int temp = array[i-1];
			
        array[i-1] = array[j];
			
        array[j] = temp;
			
    
		}

	}


}