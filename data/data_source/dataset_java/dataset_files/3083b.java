public class GPTCloneBench  {

 public static void main (String...a)  {
	
    System.out.println ("Input a string: ");
		
    Scanner sc = new Scanner (System.in);
		
    String st = sc.nextLine ();
		
    int [] charCount = new int [256];
		
    for (int i = 0;
		 i < st.length();
		 i++)  {
		
        charCount[st.charAt(i)]++;
			
    
		}
    for (int i = 0;
		 i < 256;
		 i++)  {
		
        char ch = (char) i;
			
        if (charCount[i] > 0)  {
			
            if (charCount[i] == 1)  {
				
                System.out.print (ch);
					
            
				} else  {
				
                System.out.print(ch + "" + charCount[i]);
					
            
				}
        
			}
    
		}

	}


}