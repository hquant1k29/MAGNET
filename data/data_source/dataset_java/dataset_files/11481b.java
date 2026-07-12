public class GPTCloneBench  {

 public static void main(String[] args)  {
	 
    Scanner sc = new Scanner(System.in);
		 
    while (sc.hasNextLine())  {
		 
        String line = sc.nextLine().trim();
			 
        String[] words = line.replaceAll("[a-zA-Z]", "").toLowerCase().split("s+");
			 
        HashMap<String, Integer> hmap = new HashMap<String, Integer>();
			 
        for (String word : words)  {
			 
            if (hmap.get(word) == null)  {
				 
                hmap.put(word, 1);
					 
            
				} else  {
				 
                hmap.put(word, hmap.get(word) + 1);
					 
            
				} 
        
			} 
        for (String key : hmap.keySet())  {
			 
            System.out.println("Word count: " + key + " " + hmap.get(key));
				 
        
			} 
    
		} 

	}


}