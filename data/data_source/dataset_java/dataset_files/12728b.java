public class GPTCloneBench  {

 public static void main(String[] args)  {
	 
    Scanner scanner = new Scanner(System.in);
		 
    Map<String, Integer> wordCounts = new HashMap<>();
		 
    while (scanner.hasNextLine())  {
		 
        String str = scanner.nextLine().toLowerCase().trim();
			 
        String[] words = str.split("s+");
			 
        for (String word : words)  {
			 
            int count = 0;
				 
            for (String splitWord : words)  {
				
                if (word.equals(splitWord))  {
					 
                    count++;
						 
                
					} 
            
				}
            System.out.println("Word count: " + word + " " + count);
				 
        
			} 
    
		}

	}


}