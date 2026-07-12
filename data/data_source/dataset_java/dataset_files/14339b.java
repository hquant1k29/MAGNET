public class GPTCloneBench  {

public static void main(String[] args)  {
	
    IdentityHashMap<A, String> map = new IdentityHashMap<>();
		
    map.put(new A(), "abc");
		
    map.put(new A(), "def");
		
    map.entrySet().stream().map(e -> e.getKey() + " : " + e.getValue()).forEach(System.out::println);
		

	}


}