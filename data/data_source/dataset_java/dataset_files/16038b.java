public class GPTCloneBench  {

 public static int [] genRandoms (int total, int numberOfRandoms, int minimumValue)  {
	
    int [] ret = new int [numberOfRandoms];
		
    int[] array = new int[total];
		
    for (int i = 0;
		 i < total;
		 i++)  {
		
        array[i] = i + 1;
			
    
		}
    Random rnd = new Random ();
		
    int totalLeft = total;
		
    for (int i = 0;
		
    i < numberOfRandoms;
		 i ++)  {
		
        int rndIndex = rnd.nextInt(totalLeft);
			
        ret[i] = array[rndIndex] + minimumValue;
			
        array[rndIndex] = array[totalLeft - 1];
			
        totalLeft--;
			
    
		}
    Collections.shuffle (Arrays.asList (ret), rnd);
		
    return ret;
		

	}


}