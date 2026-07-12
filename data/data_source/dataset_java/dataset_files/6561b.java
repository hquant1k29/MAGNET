public class GPTCloneBench  {

public static int[] randomArrayCreator(int total, int num, int min) {
	
    int[] arr = new int[num];
		
    int totalLeft = total;
		
    Random rand = new Random();
		
    for(int i=0;
		 i<num;
		 i++) {
		
        int remainder = num - i;
			
        int max = totalLeft - (remainder - 1) * min;
			
        int currentMin = Math.max(min, totalLeft/remainder);
			
        if(max - currentMin < 0) throw new IllegalArgumentException();
			
        int rndValue = rand.nextInt(max - currentMin);
			
        totalLeft -= arr[i] = rndValue + currentMin;
			
    
		}
    Arrays.sort(arr);
		
    return arr;
		

	}


}