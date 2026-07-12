public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
   SecureRandom random = new SecureRandom();
		
   for (int i = 0;
		 i < array.length;
		 i++)  {
		
      int randomPosition = random.nextInt(array.length);
			
      int temp = array[i];
			
      array[i] = array[randomPosition];
			
      array[randomPosition] = temp;
			
   
		}

	}


}