public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
    Random rand= new Random();
		
    for (int i = 0;
		 i < array.length;
		 i++)  {
		
        int randomIndexToSwap = rand.nextInt(array.length);
			
        int temp = array[randomIndexToSwap];
			
        array[randomIndexToSwap] = array[i];
			
        array[i] = temp;
			
    
		}

	}


}