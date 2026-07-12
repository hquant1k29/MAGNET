public class GPTCloneBench  {

 public static void main(String[] args)  {
	 
    Scanner scanner = new Scanner(System.in);
		 
    while (scanner.hasNextLine())  {
		 
        String str = scanner.nextLine();
			 
        str = str.replaceAll("[a-zA-Z]", "").toLowerCase();
			 
        String[] words = str.split("s+");
			 
        Map<String, Integer> wordMap = new HashMap<>();
			 
        for (String word : words)  {
			 
            wordMap.putIfAbsent(word, 0);
				 
            int count = wordMap.get(word);
				 
            wordMap.put(word, count + 1);
				 
        
			}
        for (Map.Entry<String, Integer> entry : wordMap.entrySet())  {
			 
            System.out.println("Word count: " + entry.getKey() + " " + entry.getValue());
				
        
			} 
    
		} 

	}


}