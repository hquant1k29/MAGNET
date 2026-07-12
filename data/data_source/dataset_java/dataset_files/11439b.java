public class GPTCloneBench  {

public static void main (String [] args)  {
	
    final int LOWER_RANGE = 500, UPPER_RANGE = 5000;
		
    final int COUNT = 50000;
		
    int lowestValue = UPPER_RANGE, highestValue = LOWER_RANGE, randomNumber;
		
    for(int i = 0;
		 i < COUNT;
		 i++)  {
		
        randomNumber = (int)(Math.random()*(UPPER_RANGE+1-LOWER_RANGE))+LOWER_RANGE;
			
        if (randomNumber<LOWER_RANGE || randomNumber>UPPER_RANGE) System.err.println("Invalid Number Range : " + randomNumber);
			
        else System.out.println(randomNumber);
			
        lowestValue=Math.min(lowestValue,randomNumber);
			 highestValue=Math.max(highestValue,randomNumber);
			
    
		}
    System.out.printf("Generated %d numbers from %d to %d%n", COUNT, lowestValue, highestValue);
		

	}


}