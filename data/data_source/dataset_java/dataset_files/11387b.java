public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner scanner = new Scanner(System.in);
		
    String str = scanner.nextLine();
		
    Map<Character, Integer> frequencyMap = new HashMap<>();
		
    for (char c : str.toCharArray())  {
		
        frequencyMap.putIfAbsent(c, 0);
			
    
		}
    for (char c : str.toCharArray())  {
		
        frequencyMap.put(c, frequencyMap.get(c) + 1);
			
    
		}
    frequencyMap.forEach((ch, freq) -> System.out.println("Frequency of " + ch + "  is:   " + freq));
		

	}


}