public class GPTCloneBench  {

public static int[] createRandomArray(int total, int number, int min) {
	
    int[] array = new int[number];
		
    int left = total;
		
    Random rand = new Random();
		
    for(int i=0;
		 i<number;
		 i++) {
		
        int remainingRolls = number - i;
			
        int max = left - (remainingRolls - 1) * min;
			
        int minRolls = Math.max(min, left/remainingRolls);
			
        if(max - minRolls<0) throw new IllegalArgumentException();
			
        int rnd = rand.nextInt(max - minRolls + 1);
			
        left -= array[i] = rnd + minRolls;
			
    
		}
    Arrays.sort(array);
		
    return array;
		

	}


}