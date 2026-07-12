public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int twoTo10 = 1024;
		
    int sum210 = 0;
		
    for (long i = 1;
		 i <= 1000;
		 i ++)  {
		
        sum210 += power(i, (long) i);
			
        sum210 = sum210 % twoTo10;
			
    
		}
    int fiveTo10 = 9_765_625;
		
    int sum510 = 0;
		
    for (long i = 1;
		 i <= 1000;
		 i ++)  {
		
        sum510 += power(i,(long) i);
			
        sum510 = sum510 % fiveTo10;
			
    
		}
    int tenTo10 = 10_000_000_000L;
		
    int answer = (sum210 * inverse (fiveTo10, twoTo10) * fiveTo10 + sum510 * inverse (twoTo10, fiveTo10) * twoTo10) % tenTo10;
		
    System.out.println (answer);
		

	}


}