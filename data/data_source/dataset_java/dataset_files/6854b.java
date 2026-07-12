public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    int[] counts = new int[4];
		
    for (char c : test.toCharArray())  {
		
        switch (Character.toLowerCase(c))  {
			
            case 'a': counts[0]++;
				 break;
				
            case 'o': counts[1]++;
				 break;
				
            case ' ': counts[2]++;
				 break;
				
            case '.': counts[3]++;
				 break;
				
        
			}
    
		}
    System.out.printf("A: %d\nO: %d\nSpace: %d\nDot: %d", counts[0], counts[1], counts[2], counts[3]);
		

	}


}