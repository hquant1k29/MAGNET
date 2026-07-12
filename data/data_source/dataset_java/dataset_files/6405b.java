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
			
        int rndValue = (int) Math.floor(Math.random() * range) + thisMin;
			
        totalLeft -= ret [i] = rndValue;
			     
    
		}
    Collections.shuffle (Arrays.asList (ret), rnd);
		
    return ret;
		

	}


}