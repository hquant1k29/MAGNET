public class GPTCloneBench  {

private static void removeEven(int[] k, int n)  {
	
    int counter = 0;
		
    IntStream.range(0, n).forEach(i ->  {
		
        if (k[i] % 2 != 0)
            k[counter++] = k[i];
			
    
		});
		
    IntStream.range(counter, n).forEach(i -> k[i] = 0);
		

	}


}