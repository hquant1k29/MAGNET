public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Map<A, String> map = new HashMap<>();
		
    map.put(new A(), "abc");
		
    map.put(new A(), "def");
		
    map.forEach((key, value) -> System.out.println("Key :" + key + " Value :" + value));
		

	}


}