public class GPTCloneBench  {

 public static void shuffleArray (int [] array)  {
	
    Random rand = new Random ();
		
    for (int i = 0;
		
    i < array.length;
		 i ++)  {
		
        int randIndex = rand.nextInt (array.length - i) + i;
			
        int temp = array [randIndex];
			
        array [randIndex] = array [i];
			
        array [i] = temp;
			
    
		}

	}


}