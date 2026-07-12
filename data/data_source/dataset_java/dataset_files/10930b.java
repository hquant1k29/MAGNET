public class GPTCloneBench  {

  public static void shuffleArray (int [] array)  {
	
    Random rand = new Random ();
		
    for (int i = 0;
		
    i < array.length;
		 i ++)  {
		
        // Generate two random numbers between 0 & array.length-1
        int randIndex1 = rand.nextInt (array.length-i);
			
        int randIndex2 = rand.nextInt (array.length-i);
			
        // Swap the elements of the random positions
        int temp = array [randIndex1];
			
        array [randIndex1] = array [randIndex2];
			
        array [randIndex2] = temp;
			
    
		}

	}


}