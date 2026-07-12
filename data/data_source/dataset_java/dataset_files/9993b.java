public class GPTCloneBench  {

 public static void main(String[] args)  {
	 
    Scanner scanner = new Scanner(System.in);
		 
    while (scanner.hasNextLine())  {
		 
        String s = scanner.nextLine();
			 
        String[] words = s.replaceAll("[a-zA-Z]", "").toLowerCase().split("s+");
			 
        Set<String> noDuplicated = new HashSet<>();
			 
        for (int i = 0;
			 i < words.length;
			 i++)  {
			 
            noDuplicated.add(words[i]);
				 
        
			} 
        for (String key : noDuplicated)  {
			 
            int count = 0;
				 
            for (int j = 0;
				 j < words.length;
				 j++)  {
				 
                if (key.equals(words[j]))  {
					 
                    count++;
						 
                
					} 
            
				} 
            System.out.println("Word count: " + key + " " + count);
				 
        
			} 
    
		} 

	}


}