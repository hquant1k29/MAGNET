public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Map<Integer, List<String>> map = new HashMap<>();
		
    map.put(1, Arrays.asList("Apple", "Mango", "Pear", "Peach"));
		
    map.put(2, Arrays.asList("Teacher", "Engineer", "Doctor", "Lawyer"));
		
    map.put(3, Arrays.asList("Asia", "Europe", "Africa", "North America", "South America", "Australia"));
		
    map.put(4, Arrays.asList("Male", "Female"));
		
    map.entrySet().stream().forEach(e -> System.out.println(e.getKey() + " " + e.getValue()));
		

	}


}