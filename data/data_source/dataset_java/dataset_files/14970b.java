public class GPTCloneBench  {

public static Comparable[] findCommonElements(Comparable[][] collections)  {
	
    return Arrays.stream(collections)
            .map(Arrays::asList)
            .reduce((a, b) ->  {
		
                List<Comparable> c = new ArrayList<>(a);
			
                c.retainAll(b);
			
                return c;
			
            
		}).orElse(Collections.emptyList())
            .toArray(new Comparable[0]);
		

	}


}