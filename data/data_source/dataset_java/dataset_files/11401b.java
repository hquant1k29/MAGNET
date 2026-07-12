public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
    int length = array.length;
		
    ThreadLocalRandom rand = ThreadLocalRandom.current();
		
    for (int i = length - 1;
		 i > 0;
		 i--)  {
		
        int index = rand.nextInt(i + 1);
			
        int temp = array[index];
			
        array[index] = array[i];
			
        array[i] = temp;
			
    
		}

	}


}