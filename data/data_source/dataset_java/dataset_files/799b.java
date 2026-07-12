public class GPTCloneBench  {

 public static void main (String...a)  {
	
    System.out.print ("Please enter a sentence: ");
		
    Scanner sc = new Scanner (System.in);
		
    String st = sc.nextLine ();
		
    int [] frequency = new int [256];
		
    for (int i = 0;
		 i < st.length();
		 i++)  {
		
        frequency[st.charAt(i)]++;
			
    
		}
    for (int i = 0;
		 i < 256;
		 i++)  {
		
        char ch = (char) i;
			
        if (frequency[i] > 0)  {
			
            if (frequency[i] == 1)  {
				
                System.out.print(ch);
					
            
				} else  {
				
                System.out.print(ch + "" + frequency[i]);
					
            
				}
        
			}
    
		}

	}


}