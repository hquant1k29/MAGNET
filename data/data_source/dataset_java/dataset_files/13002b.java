public class GPTCloneBench  {

public static void main(String args[]) {
	
    Scanner inp = new Scanner(System.in);
		
    String str = inp.nextLine();
		
    HashMap<Character, Integer> countMap = new HashMap<>();
		
    for(char c : str.toCharArray())  {
		
        countMap.put(c, countMap.getOrDefault(c, 0) + 1);
			
    
		}
    for(Map.Entry<Character, Integer> entry : countMap.entrySet()) {
		
        char ch = entry.getKey();
			
        int freq = entry.getValue();
			
        System.out.println("Frequency of " + ch + "  is:   " + freq);
			
    
		}

	}


}