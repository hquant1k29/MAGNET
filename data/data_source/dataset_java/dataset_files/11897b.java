public class GPTCloneBench  {

public static void main(String[] args)  {
	
    WeakHashMap<A, String> map = new WeakHashMap<>();
		
    map.put(new A(), "abc");
		
    map.put(new A(), "def");
		
    map.forEach((A a, String s) -> System.out.println(a + " : " + s));
		

	}


}