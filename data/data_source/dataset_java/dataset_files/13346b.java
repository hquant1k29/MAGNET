public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<Integer> numbers = Stream
        .generate(new Scanner(System.in)::nextInt)
        .limit(5)
        .collect(Collectors.toList());
		
    IntStream.range(0, numbers.size())
        .forEach(i -> System.out.println("Number " + (i + 1) + ": " + numbers.get(i)));
		

	}


}