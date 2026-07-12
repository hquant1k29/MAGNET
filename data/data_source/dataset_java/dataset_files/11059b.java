public class GPTCloneBench  {

static int search(int[] A, int K)  {
	
    java.util.List<Integer> list = java.util.Arrays.stream(A).boxed().collect(java.util.stream.Collectors.toList());
		
    return list.indexOf(K);
		

	}


}