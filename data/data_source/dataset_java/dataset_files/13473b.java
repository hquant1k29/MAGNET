public class GPTCloneBench  {

 public static void shuffleArray(int[] array)  {
	
    Random rand = new Random();
		
    for (int i = 0;
		 i < array.length;
		 i++)  {
		
        int randomIndex = rand.nextInt(array.length);
			
        int temp = array[randomIndex];
			
        array[randomIndex] = array[i];
			
        array[i] = temp;
			
    
		}

	}


}