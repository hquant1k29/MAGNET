public class GPTCloneBench  {

 public static void shuffleArray (int [] array)  {
	
    Random rand = new Random (System.nanoTime ());
		
    for (int i = 0;
		
    i < array.length;
		 i ++)  {
		
        int j = rand.nextInt (array.length);
			
        int temp = array[j];
			
        array[j] = array[i];
			
        array[i] = temp;
			
    
		}

	}


}