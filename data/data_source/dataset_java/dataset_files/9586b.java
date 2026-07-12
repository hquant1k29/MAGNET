public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
    int temp;
		
    for(int i=0;
		 i<array.length-1;
		 i++) {
		
        int randomIndex = (int) Math.floor(Math.random() * array.length);
			
        temp = array[randomIndex];
			
        array[randomIndex] = array[i];
			
        array[i] = temp;
			
    
		}

	}


}