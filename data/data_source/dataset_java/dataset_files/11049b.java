public class GPTCloneBench  {

public static void main (String args [])  {
	
    EnumMap<EWord, Integer> wordCount = new EnumMap<>(EWord.class);
		
    try  {
		
        Scanner scanner = new Scanner(new File("Test.txt"));
			
        while (scanner.hasNext())  {
			
            String word = scanner.next();
				
            EWord eWord = EWord.valueOf(word.toUpperCase());
				
            wordCount.put(eWord, wordCount.getOrDefault(eWord, 0) + 1);
				
        
			}
        scanner.close();
			
    
		} catch (FileNotFoundException e)  {
		
        e.printStackTrace();
			
    
		}
    wordCount.forEach((k, v) -> System.out.println(k.name() + " : " + v));
		

	}


}