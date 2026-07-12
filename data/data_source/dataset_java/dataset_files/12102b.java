public class GPTCloneBench  {

  public static int [] genRandoms (int total, int numberOfRandoms, int minimumValue)  {
	
    int [] ret = new int [numberOfRandoms];
		
    Random rnd = new Random ();
		
    int totalLeft = total;
		
    for (int i = 0;
		
    i < numberOfRandoms;
		 i ++)  {
		
        int rndValue = Math.abs (rnd.nextInt (totalLeft) + 1);
			
        ret[i] = rndValue + minimumValue;
			
        totalLeft -= rndValue;
			
    
		}
    Collections.shuffle (Arrays.asList (ret), rnd);
		
    return ret;
		

	}


}