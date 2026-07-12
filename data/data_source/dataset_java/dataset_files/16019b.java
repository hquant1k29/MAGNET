public class GPTCloneBench  {

public static void main(String[] args) {
	
    new CartesianIterable<>(Arrays.asList(
            Arrays.asList('A', 'B', 'C', 'D'),
            Arrays.asList('a', 'b', 'c'),
            Arrays.asList(1, 2, 3, 4)
    )).forEach(System.out::println);
		

	}


}