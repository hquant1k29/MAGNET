public class GPTCloneBench  {

public static void main(String[] args)  {
	
    StringBuilder output = new StringBuilder();
		
    Map<String, Long> counts = Stream.of("AAABBBBCC".split("")).collect(Collectors.groupingBy(str -> str, Collectors.counting()));
		
    for (Map.Entry<String, Long> entry : counts.entrySet())  {
		
        if (!entry.getKey().isEmpty()) output.append(entry.getValue()).append(entry.getKey());
			
    
		}
    System.out.println(output);
		

	}


}