public class GPTCloneBench  {

public static void main(String[] args) {
	
    List<List<Object>> llo = Arrays.asList(
            Arrays.asList('A', 'B', 'C', 'D'),
            Arrays.asList('a', 'b', 'c'),
            Arrays.asList(1, 2, 3, 4)
    );
		
    new CartesianIterable<>(llo)
            .forEach(System.out::println);
		

	}


}