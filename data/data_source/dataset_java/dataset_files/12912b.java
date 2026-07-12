public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    List<Integer> leaves = Arrays.stream(A).boxed().collect(Collectors.toList());
		
    HashSet<Integer> uniqueLeaves = new HashSet<>(leaves);
		
    return (uniqueLeaves.size() == X) ? leaves.lastIndexOf(X) : -1;
		

	}


}