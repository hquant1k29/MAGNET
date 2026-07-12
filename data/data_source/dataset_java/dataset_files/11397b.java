public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    int[] counts = IntStream.rangeClosed(0, 3).map(i -> 0).toArray();
		
    Stream.of(test.split("")).forEach(s ->  {
		
        switch (s)  {
			
            case "a":
            case "A":
                counts[0]++;
				
                break;
				
            case "o":
            case "O":
                counts[1]++;
				
                break;
				
            case " ":
                counts[2]++;
				
                break;
				
            case ".":
                counts[3]++;
				
                break;
				
        
			}
    
		});
		
    System.out.printf("%s%d%n%s%d%n%s%d%n%s%d", "A: ", counts[0], "O: ", counts[1], "Space: ", counts[2], "Dot: ", counts[3]);
		

	}


}