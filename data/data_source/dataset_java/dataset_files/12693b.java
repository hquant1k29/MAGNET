public class GPTCloneBench  {

 public static void shuffleArray(int[] array)  {
	
    Random random = new Random();
		
    int length = array.length;
		
    for (int i = length - 1;
		 i > 0;
		 i--)  {
		
        int index = random.nextInt(i + 1);
			
        int temp = array[index];
			
        array[index] = array[i];
			
        array[i] = temp;
			
    
		}

	}


}