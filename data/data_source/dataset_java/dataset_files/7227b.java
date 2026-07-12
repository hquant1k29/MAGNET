public class GPTCloneBench  {

public static int[] createRandomArray(int total, int num, int min) {
	
    int[] arr = new int[num];
		
    int totalLeft = total;
		
    Random rand = new Random();
		
    for(int i=0;
		 i<num;
		 i++) {
		
        int remaining = num - i;
			
        int max = totalLeft - (remaining - 1) * min;
			
        int minLeft = Math.max(min, totalLeft/remaining);
			
        if(max - minLeft < 0) throw new IllegalArgumentException();
			
        int rndValue = rand.nextInt(max - minLeft + 1);
			
        totalLeft -= arr[i] = rndValue + minLeft;
			
    
		}
    Arrays.sort(arr);
		
    return arr;
		

	}


}