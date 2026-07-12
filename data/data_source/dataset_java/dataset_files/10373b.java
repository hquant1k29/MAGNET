public class GPTCloneBench  {

public void printSquare(int min, int max)  {
	
    IntStream.rangeClosed(min, max).mapToObj(i -> IntStream.rangeClosed(i, max).mapToObj(Integer::toString)
            .collect(Collectors.joining()) + IntStream.range(min, i).mapToObj(Integer::toString)
            .collect(Collectors.joining())).forEach(System.out::println);
		

	}


}