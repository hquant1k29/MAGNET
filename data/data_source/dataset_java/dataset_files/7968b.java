public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] arr = new int[N];
		
    for (int index = 0;
		 index < arr.length;
		 index++)
        arr[index] = index;
		
    Random rnd = new Random();
		
    int randIdx, randVal;
		
    for (int index = 0;
		 index < arr.length;
		 index++)  {
		
        randIdx = rnd.nextInt(arr.length);
			
        randVal = arr[randIdx];
			
        arr[randIdx] = arr[index];
			
        arr[index] = randVal;
			
    
		}

	}


}