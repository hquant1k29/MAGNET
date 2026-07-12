public class GPTCloneBench  {

public static void main (String args [])  {
	
    Scanner scanner = new Scanner (System.in);
		
    System.out.print ("Enter a String : ");
		
    String str = scanner.nextLine ();
		
    int len = str.length ();
		
    for (char char1 = 'A';
		 char1 <= 'z';
		 char1 ++)  {
		
        for (char char2 = 'A';
			 char2 <= 'z';
			 char2 ++)  {
			
            String result = new String (new char []  {
				char1, char2
				});
				
            int k = 0;
				
            for (int index = 0;
				 index < len - 1;
				 index ++)  {
				
                String sub = str.substring (index, index + 2);
					
                if (result.equals (sub))  {
					
                    k ++;
						
                
					}
            
				}
            if (k > 0)  {
				
                System.out.println ("" + result + ": " + k);
					
            
				}
        
			}
    
		}

	}


}