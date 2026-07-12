public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
   int temp;
		
   for (int i = 0;
		 i < array.length;
		 i++)  {
		
      int randomPosition = (int)(Math.random() * array.length);
			
      temp = array[i];
			
      array[i] = array[randomPosition];
			
      array[randomPosition] = temp;
			
   
		} 

	}


}