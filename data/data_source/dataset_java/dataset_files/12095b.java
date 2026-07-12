public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String name = "AnuvratAnuvrat";
		
    char[] letters = name.toCharArray();
		
    Map<Character,Integer> map = new LinkedHashMap<>();
		
    for (char letter: letters)  {
		
        map.merge(letter, 1, Integer::sum);
			
    
		}
    map.entrySet().stream().filter((k) -> k.getValue()>1).forEach((k) -> System.out.println(k.getKey() + ":" + k.getValue()));
		

	}


}