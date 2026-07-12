public class GPTCloneBench  {

public static void main(String[] args)  {
	
    CartesianIterable<Object> cartesianIterable = new CartesianIterable<>(
            new ArrayList< >(
                    Arrays.asList(
                            Arrays.asList('A', 'B', 'C', 'D'),
                            Arrays.asList('a', 'b', 'c'),
                            Arrays.asList(1, 2, 3, 4)
                    )
            )
    );
		
    for(Object obj : cartesianIterable) {
		
        System.out.println(obj);
			
    
		}

	}


}