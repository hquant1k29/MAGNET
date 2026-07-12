public class GPTCloneBench  {

 public static void shuffle(int[] array)  {
	
    if(random == null) random = new Random();
		
    for (int i = 0;
		 i < array.length;
		 i++)  {
		
	   int s = i + random.nextInt(array.length - i);
			
	   int tmp = array[i];
			
	   array[i] = array[s];
			
	   array[s] = tmp;
			
    
		}

	}


}