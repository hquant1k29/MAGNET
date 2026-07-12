public class GPTCloneBench  {

public static Comparable[] findCommonElements(Comparable[][] collections)  {
	
    Set<Comparable> set = new HashSet<>(Arrays.asList(collections[0]));
		    for (Comparable[] array : collections)  {
		
        set.retainAll(new HashSet<>(Arrays.asList(array)));
			
    
		}    return set.toArray(new Comparable[0]);
		

	}


}