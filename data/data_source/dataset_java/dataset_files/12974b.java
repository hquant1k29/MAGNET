public class GPTCloneBench  {

 public static void main (String args [])  {
	
    int ci = 0, i = 0, j = 0, k = 0, l = 0;
		
    String str = null, str1 = null, result = null, subString = null;
		
    char c1 = 'A', c2 = 'A', ch = '';
		
    Scanner scan = new Scanner(System.in);
		
    System.out.print("Enter a String : ");
		
    str = scan.nextLine();
		
    i = str.length();
		
    c1 = 'A';
		
    while (c1 < 'z')  {
		
        c2 = 'A';
			
        while (c2 < 'z')  {
			
            result = new String(new char[] {
				c1, c2
				});
				
            k = 0;
				 
            j = 0;
				
            while (j < i - 1)  {
				
                subString = str.substring(j, j + 2);
					
                if (result.equals(subString))  {
					
                    k++;
						
                
					}
                j++;
					
            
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