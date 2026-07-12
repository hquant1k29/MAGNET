public class GPTCloneBench  {

 public static final int gcd(int a, int b)  {
	    if (a == Integer.MIN_VALUE)  {
		
        if (b == Integer.MIN_VALUE) throw new IllegalArgumentException ("gcd() is greater than Integer.MAX_VALUE");
			
        int x = Math.abs(b);
			
        while (x % 2 == 0)
            x /= 2;
			
        return x;
			
    
		}
    if (b == Integer.MIN_VALUE)  {
		
        int x = Math.abs(a);
			
        while (x % 2 == 0)
            x /= 2;
			
        return x;
			
    
		}
    a = Math.abs(a);
		
    b = Math.abs(b);
		    if (a == 0) return b;
		
    if (b == 0) return a;
		    int factorsOfTwoInA = Integer.numberOfTrailingZeros(a);
		
    int factorsOfTwoInB = Integer.numberOfTrailingZeros(b);
		
    int commonFactorsOfTwo = Math.min(factorsOfTwoInA, factorsOfTwoInB);
		    a >>= factorsOfTwoInA;
		
    b >>= factorsOfTwoInB;
		    int temp;
		 
    while (a != 0)  {
		 
        temp = a;
			 
        a = b % a;
			  
        b = temp;
			 
    
		} 
    return b << commonFactorsOfTwo;
		 

	}


}