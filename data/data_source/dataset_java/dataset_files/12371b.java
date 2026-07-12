public class GPTCloneBench  {

public static void main(String[] args)  {
	
    HashMap<A, String> map = new HashMap<>();
		
    A a1 = new A();
		
    A a2 = new A();
		
    map.put(a1, "abc");
		
    map.put(a2, "def");
		
    map.entrySet().forEach(e -> System.out.println(e.getKey() + " : " + e.getValue()));
		

	}


}