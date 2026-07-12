public class GPTCloneBench  {

public static Comparable[] findCommonElements(Comparable[][] collections)  {
	
    List<Comparable> commonElements = new ArrayList<>(Arrays.asList(collections[0]));
		    for (int i = 1;
		 i < collections.length;
		 i++)  {
		
        commonElements.retainAll(Arrays.asList(collections[i]));
			
    
		}    return commonElements.toArray(new Comparable[0]);
		

	}


}