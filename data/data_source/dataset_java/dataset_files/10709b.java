public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "AnuvratAnuvrat";
		
    Map <Character, Long> frequencyMap = name.chars().mapToObj(x -> (char) x).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
    frequencyMap.forEach((k, v) ->  {
		 if(v > 1) System.out.println(k + ":" + v);
			 
		});
		

	}


}