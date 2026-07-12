public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String name = "AnuvratAnuvrat";
		
    IntStream stream = name.chars();
		
    Map<Character, Long> map = stream.collect(Collectors.groupingBy(i -> (char)i, Collectors.counting()));
		
    map.forEach((k, v) ->  {
		 if (v>1) System.out.println(k + ":" + v);
			 
		});
		

	}


}