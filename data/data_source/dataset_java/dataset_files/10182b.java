public class GPTCloneBench  {

public static void main (String args [])  {
	
    Map<String, Integer> wordCount = new ConcurrentHashMap<>();
		
    try (Stream<String> lines = Files.lines(Paths.get("Test.txt")))  {
		
        lines.flatMap(line -> Arrays.stream(line.split(" ")))
            .forEach(word -> wordCount.put(word, wordCount.getOrDefault(word, 0) + 1));
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}
    wordCount.forEach((k, v) -> System.out.println(k + " : " + v));
		

	}


}