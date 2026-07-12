public class GPTCloneBench  {

public static void main (String args [])  {
	
    Map<String, Integer> wordCount = new HashMap<>();
		
    try (BufferedReader reader = Files.newBufferedReader(Paths.get("Test.txt")))  {
		
        String line;
			
        while ((line = reader.readLine()) != null)  {
			
            for (String word : line.split(" "))  {
				
                wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
					
            
				}
        
			}
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}
    wordCount.forEach((k, v) -> System.out.println(k + " : " + v));
		

	}


}