public class GPTCloneBench  {

public static void main(String[] args)  {
	
    CartesianIterable<Object> cartesianIterable = new CartesianIterable<>(
            Arrays.asList(
                    Arrays.asList('A', 'B', 'C', 'D'),
                    Arrays.asList('a', 'b', 'c'),
                    Arrays.asList(1, 2, 3, 4)
            )
    );
		
    cartesianIterable.forEach(System.out::println);
		

	}


}