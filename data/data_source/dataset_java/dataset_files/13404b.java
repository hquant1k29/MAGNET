public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "AnuvratAnuvra";
		
    Map<Character, Long> count = str.chars().mapToObj(c -> (char) c)
            .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		
    count.forEach((k, v) ->  {
		
        if(v > 1)  {
			
            System.out.println(k + ":" + v);
				
        
			}
    
		});
		

	}


}