public class GPTCloneBench  {

public static void main(String[] args)  {
	
    TreeMap<A, String> map = new TreeMap<>();
		
    map.put(new A(), "abc");
		
    map.put(new A(), "def");
		
    map.entrySet().forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));
		

	}


}