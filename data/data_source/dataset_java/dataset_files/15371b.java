public class GPTCloneBench  {

public static void shuffleArray(int[] array) {
	
    Random rand = new Random();
		
    for (int i = 0;
		 i < array.length;
		 i++)
     {
		
        int randomPosition = rand.nextInt(array.length);
			 
        int temp = array[i];
			
        array[i] = array[randomPosition];
			
        array[randomPosition] = temp;
			
    
		}

	}


}