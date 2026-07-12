public class GPTCloneBench  {

public static void main (String args [])  {
	
    Map<String, Integer> wordCount = new IdentityHashMap<>();
		
    try  {
		
        Scanner scanner = new Scanner(new File("Test.txt"));
			
        while (scanner.hasNext())  {
			
            String word = scanner.next();
				
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
				
        
			}
        scanner.close();
			
    
		} catch (FileNotFoundException e)  {
		
        e.printStackTrace();
			
    
		}
    wordCount.forEach((k, v) -> System.out.println(k + " : " + v));
		

	}


}