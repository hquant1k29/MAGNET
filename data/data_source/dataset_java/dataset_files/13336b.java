public class GPTCloneBench  {

 public static void main(String[] args)  {
	 
    Scanner scanner = new Scanner(System.in);
		 
    Map<String, Integer> wordCounts = new HashMap<>();
		 
    while (scanner.hasNextLine())  {
		 
        String input = scanner.nextLine();
			 
        String[] words = input.replaceAll("[a-zA-Z]", "").toLowerCase().split("s+");
			 
        for (String word : words)  {
			 
            wordCounts.putIfAbsent(word, 0);
				 
            wordCounts.put(word, wordCounts.get(word) + 1);
				 
        
			} 
    
		} 
    for (String key : wordCounts.keySet())  {
		 
        System.out.println("Word count: " + key + " " + wordCounts.get(key));
			 
    
		} 

	}


}