public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] array =  {
		1, 2, 3, 3, 2, 2, 4, 4, 5, 4
		};
    Map<Integer, Integer> counts = new LinkedHashMap<>();
		    for(int i : array)  {
		
        counts.compute(i,(key, value) -> (value == null) ? 1: ++value);
			
    
		}    List<Integer> cs = new ArrayList<>(counts.values());
		
    Collections.sort(cs);
		
    final int minVal = cs.get(0);
		    counts.entrySet().stream()
        .filter(entry -> entry.getValue() == minVal)
        .forEach(entry -> System.out.println("Element: " + entry.getKey() + " Number of occurences: " + minVal));
		

	}


}