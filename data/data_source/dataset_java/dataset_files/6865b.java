public class GPTCloneBench  {

public static int[] genRandoms(int total, int numberOfRandoms, int min) {
	
    int[] arr = new int[numberOfRandoms];
		
    int left = total;
		
    Random random = new Random();
		
    for(int i=0;
		 i<numberOfRandoms;
		 i++) {
		
        int rolls = numberOfRandoms-i;
			
        int max = left - (rolls - 1) * min;
			
        int minRolls = Math.max(min, left/rolls);
			
        if(max - minRolls<0) throw new IllegalArgumentException();
			
        int rnd = random.nextInt(max-minRolls);
			
        left -= arr[i] = rnd + minRolls;
			
    
		}
   Arrays.sort(arr);
		
   return arr;
		

	}


}