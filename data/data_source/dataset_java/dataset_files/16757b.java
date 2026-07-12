public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
    int index, temp;
		
    for (int i = array.length - 1;
		 i > 0;
		 i--)  {
		
        index = (int) (Math.random() * (i + 1));
			
        temp = array[index];
			
        array[index] = array[i];
			
        array[i] = temp;
			
    
		}

	}


}