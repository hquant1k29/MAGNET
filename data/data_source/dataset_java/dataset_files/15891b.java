public class GPTCloneBench  {

static int search(int[] A, int K)  {
	
    int index = java.util.Arrays.stream(A).boxed().collect(java.util.stream.Collectors.toList()).lastIndexOf(K);
		
    return index >= 0 ? index : -1;
		

	}


}