public class GPTCloneBench  {

 public static void shuffle(int[] array)  {
	
    if(random == null) random = new Random();
		
    for (int x = 0;
		 x < 100;
		 x++)  {
		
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


}