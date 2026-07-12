public class GPTCloneBench  {

public static void main(String args[])  {
	
    Map<String, Long> wordCount = Files.lines(Paths.get("Test.txt"))
        .flatMap(line -> Arrays.stream(line.split(" ")))
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		    wordCount.forEach((k, v) -> System.out.println(k + " : " + v));
		

	}


}