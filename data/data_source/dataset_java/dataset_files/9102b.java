public class GPTCloneBench  {

public static void main(String[] args) {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    int[] counts = new int[4];
		
    test.chars().forEach(c ->  {
		
        switch (c)  {
			
            case 'A' : case 'a' : counts[0]++;
				 break;
				
            case 'O' : case 'o' : counts[1]++;
				 break;
				
            case ' ' : counts[2]++;
				 break;
				
            case '.' : counts[3]++;
				 break;
				
        
			}
    
		});
		
    Stream.of('A', 'O', ' ', '.').forEach(c -> System.out.printf("%s: %d\n", c, counts["AO .".indexOf(c)]));
		

	}


}