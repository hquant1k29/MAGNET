public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
    IntStream.range(0, array.length).forEach(i ->  {
		
        int random = i + new Random().nextInt(array.length - i);
			
        int temp = array[i];
			
        array[i] = array[random];
			
        array[random] = temp;
			
    
		});
		

	}


}