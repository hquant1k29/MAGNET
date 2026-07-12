public class GPTCloneBench  {

 public static Comparable[] findCommonElements(Comparable[][] collections)  {
	
    return Arrays.stream(collections)
            .map(HashSet::new)
            .reduce((a, b) ->  {
		
                a.retainAll(b);
			
                return a;
			
            
		}).get().toArray(new Comparable[0]);
		

	}


}