public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    List <String> words = new ArrayList <String> ();
		
    while (scan.hasNextLine ())  {
		
        String s = scan.nextLine ();
			
        s = s.replaceAll("[a-zA-Z]", "").toLowerCase();
			
        words.addAll (Arrays.asList (s.split("s+")));
			
    
		}
    Map<String, Integer> wordCount = new HashMap<>();
		
    for (String word : words)  {
		
        wordCount.putIfAbsent(word, 0);
			
        wordCount.put(word, wordCount.get(word) + 1);
			
    
		}
    for (String key : wordCount.keySet())  {
		
        System.out.println("Word count: " + key + " " + wordCount.get(key));
			
    
		}

	}


}