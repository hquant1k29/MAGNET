public class GPTCloneBench  {

public static int[] generateRandoms(int sum, int count, int min) {
	
    int[] array = new int[count];
		
    int left = sum;
		
    Random random = new Random();
		
    for(int i=0;
		 i<count;
		 i++) {
		
        int remaining = count-i;
			
        int max = left - (remaining - 1) * min;
			
        int minRemaining = Math.max(min, left/remaining);
			
        if(max - minRemaining<0) throw new IllegalArgumentException();
			
        int randomValue = random.nextInt(max-minRemaining);
			
        left -= array[i] = randomValue + minRemaining;
			
    
		}
    Collections.shuffle(Arrays.asList(array), random);
		
    return array;
		

	}


}