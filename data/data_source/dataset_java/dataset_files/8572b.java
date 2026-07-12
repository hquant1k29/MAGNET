public class GPTCloneBench  {

public static int[] getRandomNumbers(int total, int number, int min) {
	
    int[] nums = new int[number];
		
    int leftOver = total;
		
    Random random = new Random();
		
    for(int i=0;
		 i<number;
		 i++) {
		
        int remainingRolls = number - i;
			
        int thisMax = leftOver - (remainingRolls - 1) * min;
			
        int thisMin = Math.max(min, leftOver/remainingRolls);
			
        if(thisMax - thisMin < 0) throw new IllegalArgumentException();
			
        int rndValue = thisMax - thisMin;
			
        leftOver -= nums[i] = rndValue+thisMin;
			
    
		}
    Arrays.sort(nums);
		
    return nums;
		

	}


}