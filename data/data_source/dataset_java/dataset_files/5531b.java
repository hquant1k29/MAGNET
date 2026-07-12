public class GPTCloneBench  {

public static int [] genRandoms (int total, int numberOfRandoms, int minimumValue)  {
	
    int [] ret = new int [numberOfRandoms];
		
    Random rnd = new Random ();
		
    int totalLeft = total;
		
    for (int i = 0;
		
    i < numberOfRandoms;
		 i ++)  {
		
        final int rollsLeft = numberOfRandoms - i;
			
        int thisMax = totalLeft - (rollsLeft - 1) * minimumValue;
			
        int thisMin = Math.max (minimumValue, totalLeft / rollsLeft);
			
        int range = thisMax - thisMin;
			
        if (range < 0) throw new IllegalArgumentException ("Cannot have " + minimumValue + " * " + numberOfRandoms + " < " + total);
			
        int rndValue = range;
			
        boolean isDone = false;
			
        int j = 0;
			
        while (!isDone)  {
			
            if (j * j < rollsLeft) rndValue = rnd.nextInt (rndValue + 1);
				
            else isDone = true;
				
            j++;
				
        
			}
        totalLeft -= ret [i] = rndValue + thisMin;
			
    
		}
    Collections.shuffle (Arrays.asList (ret), rnd);
		
    return ret;
		

	}


}