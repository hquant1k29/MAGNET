public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
    int temp;
		
    for(int i=array.length-1;
		 i>0;
		 i--) {
		
        int randomIndex = (int) Math.floor(Math.random() * i);
			
        temp = array[randomIndex];
			
        array[randomIndex] = array[i];
			
        array[i] = temp;
			
    
		}

	}


}