public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    System.out.println("Input word: ");
		
    String word = new java.util.Scanner(System.in).nextLine();
		
    int[] count = new int[256];
		
    word.chars().forEach(c -> count[c]++);
		
    for (int i = 0;
		 i < 256;
		 ++i)  {
		
        if (count[i] > 0)  {
			
            System.out.println((char) i + ": " + count[i]);
				
        
			}
    
		}

	}


}