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
			
        if (thisMax < 0) throw new IllegalArgumentException ("Cannot have " + minimumValue + " * " + numberOfRandoms + " < " + total);
			
        int rndValue = (int) (rnd.nextDouble() * thisMax);
			
        ret[i] = rndValue + minimumValue;
			
        totalLeft -= rndValue;
			
    
		}
    Collections.shuffle (Arrays.asList (ret), rnd);
		
    return ret;
		

	}


}