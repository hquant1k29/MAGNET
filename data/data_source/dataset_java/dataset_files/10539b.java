public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "AnuvratAnuvrat";
		
    Map<Character, Long> freqMap = name.chars().boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
    freqMap.forEach((k,v)-> {
		 if(v>1) System.out.println((char)k.intValue()+":"+v);
			 
		});
		

	}


}