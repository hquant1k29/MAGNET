public class GPTCloneBench  {

 public static void shuffle(int[] array)  {
	
    if(random == null) random = new Random();
		
    int length = array.length;
		
    for (int i = 0;
		 i < length;
		 i++)  {
		
		int swapIndex = random.nextInt(length);
			
		int swapValue = array[swapIndex];
			
		array[swapIndex] = array[i];
			
		array[i] = swapValue;
			
    
		}

	}


}