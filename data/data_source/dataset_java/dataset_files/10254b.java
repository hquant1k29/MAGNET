public class GPTCloneBench  {

public static void main (String args [])  {
	
    Map<String, Integer> wordCount = new LinkedHashMap<>();
		
    try (Stream<String> lines = Files.lines(Paths.get("Test.txt")))  {
		
        lines.flatMap(line -> Arrays.stream(line.split("\\W+")))
            .collect(Collectors.toMap(
                Function.identity(),
                word -> 1,
                Integer::sum,
                () -> wordCount));
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}
    wordCount.forEach((k, v) -> System.out.println(k + " : " + v));
		

	}


}