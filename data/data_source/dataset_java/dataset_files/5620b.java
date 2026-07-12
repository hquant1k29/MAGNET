public class GPTCloneBench  {

private int [] randNums (int total, int n)  {
	
    final int [] results = new int [n];
		
    if (total == 0)  {
		
        Arrays.fill (results, 0);
			
        return results;
			
    
		}
    BigInteger sum = BigInteger.ZERO;
		
    while (true)  {
		
        int randomNumber = new BigInteger (256, rand).intValue ();
			
        sum = sum.add (BigInteger.valueOf(randomNumber));
			
        if (sum.compareTo (BigInteger.ZERO) == 0)  {
			
            continue;
				
        
			}
        for (int i = 0;
			
        i < n;
			 ++ i)  {
			
            results [i] = (randomNumber % (total + 1)) % sum.intValue();
				
        
			}
        return results;
			
    
		}

	}


}