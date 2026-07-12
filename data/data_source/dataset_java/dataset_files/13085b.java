public class GPTCloneBench  {

 public static void duplication()  {
	
    int[] array = new int[20];
		
    for (int i = 0;
		 i < 20;
		 i++)
     {
		
        int temp;
			
        do  {
			
            temp = new Random().nextInt(100) + 1;
				
        
			} while (IntStream.of(array).anyMatch(x -> x == temp));
			
        array[i] = temp;
			
    
		}

	}


}