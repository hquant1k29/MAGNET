public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner scanner = new Scanner(System.in);
		
    String str = scanner.nextLine();
		
    Map<Character, Integer> freqMap = new ConcurrentHashMap<>();
		
    for (char c : str.toCharArray())  {
		
        freqMap.merge(c, 1, Integer::sum);
			
    
		}
    freqMap.entrySet().forEach(entry -> System.out.println("Frequency of " + entry.getKey() + "  is:   " + entry.getValue()));
		

	}


}