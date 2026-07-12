public class GPTCloneBench  {

public void printSquare(int min, int max)  {
	
    String square = Pattern.compile("").splitAsStream(
            IntStream.range(min, max + 1).mapToObj(
                    i -> i + IntStream.concat(
                            IntStream.range(i + 1, max + 1),
                            IntStream.range(min, i)).mapToObj(Integer::toString)
                            .collect(Collectors.joining())
            ).collect(Collectors.joining("\n"))
    ).map(s -> s + "\n").collect(Collectors.joining());
		
    System.out.print(square);
		

	}


}