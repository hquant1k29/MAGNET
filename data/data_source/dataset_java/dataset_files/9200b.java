public class GPTCloneBench  {

public static void main(String... a) {
	
    System.out.print("Enter the String: ");
		
    Scanner input = new Scanner(System.in);
		
    String userInput = input.nextLine();
		
    int[] charactersArray = new int[256];
		
    
    for (int idx = 0;
		 idx < userInput.length();
		 idx++) {
		
        charactersArray[userInput.charAt(idx)]++;
			
    
		}
    for (int idx = 0;
		 idx < 256;
		 idx++) {
		
        char currChar = (char) idx;
			
        if(charactersArray[idx] > 0) {
			
            System.out.print(charactersArray[idx] == 1 ? currChar : currChar + String.valueOf(charactersArray[idx]));
				
        
			}
    
		}

	}


}