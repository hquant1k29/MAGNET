public class GPTCloneBench  {

 public static void shuffle(int[] array)  {
	
    if(random == null) random = new Random();
		
    int index, temp;
		
    for (int i = array.length - 1;
		 i > 0;
		 i--)  {
		
		index = random.nextInt(i + 1);
			
		temp = array[index];
			
		array[index] = array[i];
			
		array[i] = temp;
			
    
		}

	}


}