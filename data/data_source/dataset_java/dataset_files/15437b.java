public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "aaabbbbbaccc";
		
    String result = Stream.of(s.split(""))
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
        .entrySet().stream()
        .map(e -> e.getKey() + e.getValue().toString())
        .collect(Collectors.joining());
		
    System.out.println(result);
		

	}


}