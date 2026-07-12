public class GPTCloneBench  {

public static void main (String args [])  {
	
    TreeMap<String, AtomicInteger> wordCount = new TreeMap<>();
		
    try (Scanner scanner = new Scanner(new File("Test.txt")))  {
		
        while (scanner.hasNext())  {
			
            String word = scanner.next();
				
            wordCount.computeIfAbsent(word, k -> new AtomicInteger()).incrementAndGet();
				
        
			}
    
		} catch (FileNotFoundException e)  {
		
        e.printStackTrace();
			
    
		}
    wordCount.forEach((k, v) -> System.out.println(k + " : " + v.get()));
		

	}


}