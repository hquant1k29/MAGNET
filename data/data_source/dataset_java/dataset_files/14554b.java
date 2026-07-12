public class GPTCloneBench  {

 public static void shuffleArray (int [] array)  {
	
    Random rand = new Random ();
		
    for (int i = 0;
		
    i < array.length;
		 i ++)  {
		
        int randomChoose =  i + rand.nextInt(array.length - i);
			
        int temp = array[randomChoose];
			
        array[randomChoose] = array[i];
			
        array[i] = temp;
			
    
		}

	}


}