public class GPTCloneBench  {

public static int[] randomNumberArray(int total, int number, int min) {
	
    int[] arr = new int[number];
		
    int left = total;
		
    Random random = new Random();
		
    for(int i=0;
		 i<number;
		 i++) {
		
        int remainingRolls = number - i;
			 
        int max = left - (remainingRolls - 1) * min;
			
        int minRolls = Math.max(min, left/remainingRolls);
			
        if(max - minRolls<0) throw new IllegalArgumentException();
			
        int rnd = random.nextInt(max - minRolls + 1);
			
        left -= arr[i] = rnd + minRolls;
			
    
		}
    Arrays.sort(arr);
		
    return arr;
		

	}


}