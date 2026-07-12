public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "abcdabghplhhnfl".toLowerCase();
		
    str.chars()
            .mapToObj(i -> (char) i)
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            .forEach((character, count) ->  {
		
                if (count > 1)
                    System.out.println("'" + character + "' comes " + count + " times.");
			
            
		});
		

	}


}