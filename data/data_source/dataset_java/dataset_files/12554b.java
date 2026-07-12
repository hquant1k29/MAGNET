public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<List<Object>> list = Stream.of(
            Arrays.asList('A', 'B', 'C', 'D'),
            Arrays.asList('a', 'b', 'c'),
            Arrays.asList(1, 2, 3, 4))
            .collect(Collectors.toList());
		
    new CartesianIterable<Object>(list)
            .forEach(System.out::println);
		

	}


}