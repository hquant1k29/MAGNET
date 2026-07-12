public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner inp = new Scanner(System.in);
		
    String str = inp.nextLine();
		
    Map<Character, Integer> map = new LinkedHashMap<>();
		
    for (char c : str.toCharArray())  {
		
        map.put(c, map.getOrDefault(c, 0) + 1);
			
    
		}
    map.entrySet().forEach(entry-> System.out.println("Frequency of " + entry.getKey() + "  is:   " + entry.getValue()));
		

	}


}