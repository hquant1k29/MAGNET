public class GPTCloneBench  {

 public static void main(String[] args)  {
	 
    Scanner scanner = new Scanner(System.in);
		 
    while (scanner.hasNextLine())  {
		 
        String str = scanner.nextLine().toLowerCase().trim();
			 
        String[] words = str.split("s+");
			 
        Map<String, Integer> map = new HashMap<>();
			 
        for (String word : words)  {
			 
            int count = 0;
				 
            for (String splitWord : words)  {
				 
                if (word.equals(splitWord))  {
					 
                    count++;
						 
                
					} 
            
				}
            map.put(word, count);
				 
        
			} 
        for (String word : map.keySet())  {
			 
            System.out.println("Word count: " + word + " " + map.get(word));
				
        
			} 
    
		} 

	}


}