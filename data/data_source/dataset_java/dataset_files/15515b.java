public class GPTCloneBench  {

public static void main(String args[]) throws IOException  {
	
    int len, count;
		
    char c1, c2;
		
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
    System.out.print("Enter a String : ");
		
    String str = br.readLine();
		
    len = str.length();
		
    for (c1 = 'A';
		 c1 <= 'z';
		 c1++)  {
		
        for (c2 = 'A';
			 c2 <= 'z';
			 c2++)  {
			
            String pair = new String(new char[] {
				c1, c2
				});
				
            count = 0;
				
            for (int j = 0;
				 j < len - 1;
				 j++)  {
				
                String substr = str.substring(j, j + 2);
					
                if (pair.equals(substr))  {
					
                    count++;
						
                
					}
            
				}
            if (count > 0)  {
				
                System.out.println(pair + ": " + count);
					
            
				}
        
			}
    
		}

	}


}