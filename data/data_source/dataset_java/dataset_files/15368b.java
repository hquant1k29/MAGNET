public class GPTCloneBench  {

public static void main(String args[])  {
	
    Scanner inp = new Scanner(System.in);
		
    String str = inp.nextLine();
		
    Map<Character, Integer> countMap = new HashMap<>();
		
    for (char c : str.toCharArray())  {
		
        countMap.put(c, countMap.getOrDefault(c, 0) + 1);
			
    
		}
    countMap.forEach((ch, count) -> System.out.println("Frequency of " + ch + "  is:   " + count));
		

	}


}