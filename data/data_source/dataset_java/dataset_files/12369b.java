public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    Set<Integer> leaves = IntStream.of(A).boxed().collect(Collectors.toCollection(HashSet::new));
		
    return (leaves.size() == X) ? leaves.size() - 1 : -1;
		

	}


}