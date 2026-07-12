public class GPTCloneBench  {

public static void main(String [] args)  {
	
    String s = "aaabbbbbaccc";
		
    String res = Stream.of(s.split(""))
        .map(i -> i.charAt(0))
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
        .entrySet().stream()
        .map(e -> e.getKey().toString()+ e.getValue())
        .collect(Collectors.joining());
		
    System.out.println(res);
		

	}


}