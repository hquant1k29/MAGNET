public class GPTCloneBench  {

 public static void main(String[] args) {
	
    System.out.println("Type here: ");
		
    Scanner scan = new Scanner(System.in);
		
    String input = scan.nextLine();
		
    int[] occurrences = new int[256];
		
    for(char ch : input.toCharArray()) {
		
        occurrences[ch]++;
			
    
		}
    for(int i=0;
		 i<256;
		 ++i) {
		
        if(occurrences[i] > 0) {
			
            System.out.println((char)i + " appears " + occurrences[i] + " times");
				
        
			}
    
		}

	}


}