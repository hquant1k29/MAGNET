public class GPTCloneBench  {

public static final int gcd (int a, int b)  {
	
    if (a == Integer.MIN_VALUE || b == Integer.MIN_VALUE) throw new IllegalArgumentException ("gcd() is greater than Integer.MAX_VALUE");
		
    a = Math.abs (a);
		
    b = Math.abs (b);
		
    if (a == 0 || b == 0) return a + b;
		
    int factorsOfTwoInA = Integer.numberOfTrailingZeros (a), factorsOfTwoInB = Integer.numberOfTrailingZeros (b), commonFactorsOfTwo = Math.min (factorsOfTwoInA, factorsOfTwoInB);
		
    a>>= factorsOfTwoInA;
		
    b>>= factorsOfTwoInB;
		
    while (a != b)  {
		
        if (a > b)  {
			
            int temp = (a - b);
				
            a = Math.abs(temp);
				
            if(a==0) a =1;
				
            a>>= Integer.numberOfTrailingZeros (a);
				
        
			} else  {
			
            int temp = (b - a);
				
            b = Math.abs(temp);
				
            if (b == 0) b = 1;
				
            b>>= Integer.numberOfTrailingZeros (b);
				
        
			}
    
		}
    return a << commonFactorsOfTwo;
		

	}


}