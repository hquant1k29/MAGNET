public class GPTCloneBench  {

 public static void shuffleArray (int [] array)  {
	
    Random rand = new Random ();
		
    for (int i = 0;
		 i < array.length;
		 i++)  {
		
        int j = rand.nextInt(array.length - 1);
			
        int temp = array[i];
			
        array[i] = array[j];
			
        array[j] = temp;
			
    
		}

	}


}