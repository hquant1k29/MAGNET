public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int minLimit = 300, maxLimit = 3000, totalCount = 300000, minValue = maxLimit, maxValue = minLimit, number;
		
    Random rand = new Random();
		
    for(int i = 0;
		 i < totalCount;
		 i++) {
		
        number = minLimit + rand.nextInt(maxLimit - minLimit);
			
        if (number < minLimit || number > maxLimit) System.err.println("Value Out of Bounds:" + number);
			
        else System.out.println(number);
			
        minValue = Math.min(minValue, number);
			 maxValue = Math.max(maxValue, number);
			
    
		}
    System.out.println("Generated "+ totalCount +" numbers from " + minValue + " to " + maxValue);
		

	}


}