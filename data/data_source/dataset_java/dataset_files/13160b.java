public class GPTCloneBench  {

 public static void main(String[] args)  {
	 
    Scanner scanner = new Scanner(System.in);
		 
    while (scanner.hasNextLine())  {
		 
        String str = scanner.nextLine();
			 
        String[] words = str.replaceAll("a-zA-Z", "").toLowerCase().split("s+");
			 
        Map<String, Integer> wordMap = new HashMap<>();
			 
        for (String word : words)  {
			
            Integer count = wordMap.get(word);
				 
            if (count == null)  {
				 
                count = 0;
					 
            
				}
            wordMap.put(word, count + 1);
				 
        
			} 
        for (Map.Entry<String, Integer> entry : wordMap.entrySet())  {
			 
            System.out.println("Word count: " + entry.getKey() + " " + entry.getValue());
				
        
			} 
    
		} 

	}


}