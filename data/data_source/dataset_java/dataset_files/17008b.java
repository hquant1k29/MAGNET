public class GPTCloneBench  {

 public static void main(String[] args) {
	
    System.out.print("Type the line");
		
    Scanner scanner = new Scanner(System.in);
		
    String line = scanner.nextLine();
		
    int []count = new int[256];
		
    for(char c : line.toCharArray()) {
		
        count[c]++;
			
    
		}
    for(int i=0;
		 i<256;
		 i++) {
		
        if(count[i] > 1)  {
			
            System.out.println((char)i + " is repeated " + count[i] + " times");
				
        
			}
    
		}

	}


}