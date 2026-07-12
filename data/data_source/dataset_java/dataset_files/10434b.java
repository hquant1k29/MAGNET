public class GPTCloneBench  {

public static Comparable[] findCommonElements(Comparable[][] collections)  {
	
    Set<Comparable> commonElements = new HashSet<>(Arrays.asList(collections[0]));
		    Arrays.stream(collections).skip(1).forEach(arr -> commonElements.retainAll(Arrays.asList(arr)));
		    return commonElements.toArray(new Comparable[0]);
		

	}


}