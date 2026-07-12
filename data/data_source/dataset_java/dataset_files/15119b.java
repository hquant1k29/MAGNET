public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
   for(int i = 0;
		 i < array.length;
		 i++)  {
		
      int randomIndex = (int)(Math.random() * array.length);
			
      int temp = array[i];
			
      array[i] = array[randomIndex];
			
      array[randomIndex] = temp;
			
   
		}

	}


}