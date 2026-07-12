public class GPTCloneBench  {

 public static void main(String[] args)  {
	 
    Scanner scanner = new Scanner(System.in);
		 
    List<String> words = new ArrayList<>();
		 
    while (scanner.hasNextLine())  {
		 
        String line = scanner.nextLine().replaceAll("a-zA-Z", "").toLowerCase();
			
        words.addAll(Arrays.asList(line.split("s+")));
			 
    
		}
    Map<String, Integer> wordCount = new HashMap<>();
		 
    for (String word : words)  {
		
        if(!wordCount.containsKey(word))  {
			
            wordCount.put(word, 1);
				 
        
			} else  {
			
            int count = wordCount.get(word);
				 
            wordCount.put(word, count + 1);
				
        
			}
    
		}
    for (Map.Entry<String, Integer> entry : wordCount.entrySet())  {
		
        System.out.println("Word count: " + entry.getKey() + " " + entry.getValue());
			 
    
		}

	}


}