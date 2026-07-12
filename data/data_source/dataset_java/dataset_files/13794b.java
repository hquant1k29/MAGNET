public class GPTCloneBench  {

public static void main(String[] args)  {
	 
  String name = "AnuvratAnuvra";
		
  Map<Character, Boolean> map = new HashMap<>();
		
  for (char c : name.toCharArray())
    map.put(c, !map.containsKey(c));
		
  map.entrySet().stream().filter(e -> !e.getValue()).forEach(e -> System.out.println(e.getKey() + " : " + e.getValue()));
		

	}


}