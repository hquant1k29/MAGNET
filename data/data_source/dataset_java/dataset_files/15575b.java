public class GPTCloneBench  {

public static void shuffleArray(int[] array)  {
	
    int n = array.length;
		
    for (int i = 0;
		 i < n;
		 i++)  {
		
        int random = i + (int) (Math.random() * (n-i));
			
        int temp = array[random];
			
        array[random] = array[i];
			
        array[i] = temp;
			
    
		}

	}


}