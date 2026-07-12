public class GPTCloneBench  {

public static void main(String[] args)  {
	
    LinkedHashMap<A, String> map = new LinkedHashMap<>();
		
    map.put(new A(), "abc");
		
    map.put(new A(), "def");
		
    map.keySet().forEach(key -> System.out.println(key + " : " + map.get(key)));
		

	}


}