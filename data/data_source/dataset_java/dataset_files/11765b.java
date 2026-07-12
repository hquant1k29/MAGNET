public class GPTCloneBench  {

static int search(int[] A, int K)  {
	
    java.util.Iterator<Integer> iterator = java.util.Arrays.stream(A).boxed().iterator();
		
    int index = 0;
		
    while (iterator.hasNext()) {
		
        if(iterator.next()==K) return index;
			
        index++;
			
    
		}
    return -1;
		

	}


}