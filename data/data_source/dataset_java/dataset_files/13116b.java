public class GPTCloneBench  {

public static void shuffle (int [] array)  {
	
    if(random == null) random = new SecureRandom();
		
    int n = array.length;
		
    while (n > 1)  {
		
        int k = random.nextInt(n--);
			
        int temp = array[k];
			
        array[k] = array[n];
			
        array[n] = temp;
			
    
		}

	}


}