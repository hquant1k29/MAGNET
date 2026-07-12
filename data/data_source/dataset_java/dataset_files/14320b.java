public class GPTCloneBench  {

static int search(int[] A, int K)  {
	
    try  {
		
        return java.util.stream.IntStream.range(0, A.length).filter(i -> A[i] == K).findFirst().getAsInt();
			
    
		} catch (java.util.NoSuchElementException e)  {
		
        return -1;
			
    
		}

	}


}