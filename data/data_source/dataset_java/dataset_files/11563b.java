public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Console console = System.console();
		
    System.out.print("Enter a String : ");
		
    String inputStr = console.readLine();
		
    int length = inputStr.length();
		
    for (char char1 = 'A';
		 char1 <= 'z';
		 char1++)  {
		
        for (char char2 = 'A';
			 char2 <= 'z';
			 char2++)  {
			
            String pair = new String(new char[] {
				char1, char2
				});
				
            int counter = 0;
				
            for (int j = 0;
				 j < length - 1;
				 j++)  {
				
                String sub = inputStr.substring(j, j + 2);
					
                if (pair.equals(sub))  {
					
                    counter++;
						
                
					}
            
				}
            if (counter > 0)  {
				
                System.out.println(pair + ": " + counter);
					
            
				}
        
			}
    
		}

	}


}