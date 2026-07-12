public class GPTCloneBench  {

public static void main (String [] args)  {
	
    long[] results = IntStream.range(0, 30).mapToLong(i ->  {
		
        return new long[]  {
			throwCatchLoop (), newExceptionLoop (), newObjectLoop (), newNoStackExceptionLoop ()
			};
    
		}).reduce(new long[4], (a, b) ->  {
		
        for (int i = 0;
			 i < 4;
			 i++) a[i] += b[i];
			
        return a;
			
    
		});
		
    printResult(results[0], results[1], results[2], results[3]);
		

	}


}