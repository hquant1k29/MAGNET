public class GPTCloneBench  {

    public static void main(String[] args) throws IOException  {
	
        String ch;
		
        Scanner scanner = new Scanner(System.in);
		
        ch = scanner.nextLine();
		
        Map<Character, Integer> frequencyCount = new HashMap<>();
		
        for(char c: ch.toCharArray())
            frequencyCount.put(c, frequencyCount.getOrDefault(c, 0) + 1);
		
        frequencyCount.forEach((c, count) -> System.out.println(c + " " + count + " Times"));
		

	}


}