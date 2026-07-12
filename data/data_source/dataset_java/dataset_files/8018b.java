public class GPTCloneBench  {

 public static void main (String args [])  {
	
    int ci = 0, i = 0, j = 0, k = 0, l = 0;
		
    String str = null, str1 = null, result = null, subString = null;
		
    char c1 = 'A', c2 = 'A', ch = '';
		
    Scanner scan = new Scanner(System.in);
		
    System.out.print("Enter a String : ");
		
    str = scan.nextLine();
		
    i = str.length();
		
    while (c1 <= 'z')  {
		
        while (c2 <= 'z')  {
			
            result = new String(new char[] {
				c1, c2
				});
				
            k = 0;
				
            int jParser = 0;
				
            while (jParser < i - 1)  {
				
                subString = str.substring(jParser, jParser + 2);
					
                if (result.equals(subString))  {
					
                    k++;
						
                
					}
                jParser++;
					
            
				}
            if (k > 0)  {
				
                System.out.println("" + result + ": " + k);
					
            
				}
            c2++;
				
        
			}
        c1++;
			
    
		}

	}


}