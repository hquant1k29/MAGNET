public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Stream.of(
            Arrays.asList('A', 'B', 'C', 'D'),
            Arrays.asList('a', 'b', 'c'),
            Arrays.asList(1, 2, 3, 4)
    )
    .map(CartesianIterable::new)
    .forEach(list -> list.forEach(System.out::println));
		

	}


}