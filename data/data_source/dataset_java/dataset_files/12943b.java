public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str;
		
    char c1, c2;
		
    Scanner scan = new Scanner(System.in);
		
    System.out.print("Enter a String : ");
		
    str = scan.nextLine();
		
    int strLen = str.length();
		
    for (c1 = 'A';
		 c1 <= 'z';
		 c1++)  {
		
        for (c2 = 'A';
			 c2 <= 'z';
			 c2++)  {
			
            String pair = new String(new char[] {
				c1, c2
				});
				
            int k = 0;
				
            for (int j = 0;
				 j < strLen - 1;
				 j++)  {
				
                String tempStr = str.substring(j, j + 2);
					
                if (pair.equals(tempStr))  {
					
                    k++;
						
                
					}
            
				}
            if (k > 0)  {
				
                System.out.println(pair + ": " + k);
					
            
				}
        
			}
    
		}

	}


}