public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
   IntStream.range(0, array.length)
            .forEach(i ->  {
		
                int randomPosition = (int)(Math.random() * array.length);
			
                int tmp = array[i];
			
                array[i] = array[randomPosition];
			
                array[randomPosition] = tmp;
			
            
		});
		

	}


}