public class GPTCloneBench  {

public static void main(String[] args)  {
	
    EnumMap<A, String> map = new EnumMap<>(A.class);
		
    map.put(A.VALUE1, "abc");
		
    map.put(A.VALUE2, "def");
		
    map.entrySet().stream().map(e -> e.getKey() + " : " + e.getValue()).forEach(System.out::println);
		

	}


}