public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    float twoTo10 = 1024;
		
    float sum210 = 0;
		
    for (float i = 1;
		 i <= 1000;
		 i ++)  {
		
        sum210 += (float) Math.pow (i, i);
			
        sum210 %= twoTo10;
			
    
		}
    float fiveTo10 = 9_765_625;
		
    float sum510 = 0;
		
    for (float i = 1;
		 i <= 1000;
		 i ++)  {
		
        sum510 += (float) Math.pow (i, i);
			
        sum510 %= fiveTo10;
			
    
		}
    float tenTo10 = 10_000_000_000L;
		
    float answer = (sum210 * inverse (fiveTo10, twoTo10) * fiveTo10 + sum510 * inverse (twoTo10, fiveTo10) * twoTo10) % tenTo10;
		
    System.out.println (answer);
		

	}


}