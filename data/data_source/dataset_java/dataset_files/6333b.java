public class GPTCloneBench  {

public static int[] generateRandomArray(int total, int number, int min) {
	
    int[] numbers = new int[number];
		
    int left = total;
		
    Random random = new Random();
		
    for(int i=0;
		 i<number;
		 i++) {
		
        int remaining = number - i;
			
        int max = left - (remaining - 1) * min;
			
        int minRemaining = Math.max(min, left/remaining);
			
        if(max - minRemaining<0) throw new IllegalArgumentException();
			
        int randomValue = random.nextInt(max - minRemaining);
			
        left -= numbers[i] = randomValue + minRemaining;
			
    
		}
    Arrays.sort(numbers);
		
    return numbers;
		

	}


}