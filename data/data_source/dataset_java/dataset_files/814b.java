public class GPTCloneBench  {

private static int scoring(final char[] c, final char[] d, final int x, final int y)  {
	
    final int result;
		
    if (x >= c.length || y >= d.length)  {
		
        result = 0;
			
    
		} else if (c[x] == d[y])  {
		
        result = 1 + scoring (c, d, x + 1, y + 1);
			
    
		} else  {
		
        final int a;
			
        final int b;
			
        a = scoring (c, d, x + 1, y);
			
        b = scoring (c, d, x, y + 1);
			
        result = Math.max (a, b);
			
    
		}
    return (result);
		

	}


}