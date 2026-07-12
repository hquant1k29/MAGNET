public class GPTCloneBench  {

public static Comparable[] findCommonElements(Comparable[][] collections)  {
	
    Set<Comparable> commonSet = new HashSet<>(Arrays.asList(collections[0]));
		    for (int j = 1;
		 j < collections.length;
		 j++)  {
		
        commonSet.retainAll(Arrays.asList(collections[j]));
			
    
		}    return commonSet.toArray(new Comparable[0]);
		

	}


}