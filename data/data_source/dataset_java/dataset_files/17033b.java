public class GPTCloneBench  {

 public static void shuffle(int[] array)  {
	
    if(random == null) random = new Random();
		
    for (int i = 0;
		 i < array.length;
		 i++)  {
		
		int swapWith = random.nextInt(array.length);
			
		int temp = array[swapWith];
			
		array[swapWith] = array[i];
			
		array[i] = temp;
			
    
		}

	}


}