public class GPTCloneBench  {

 public static void main (String...a)  {
	
    System.out.print ("Enter the String:");
		
    Scanner sc = new Scanner (System.in);
		
    String st = sc.nextLine ();
		
    int [] ar = new int [st.length ()];
		
    for (int i = 0;
		 i < st.length ();
		 i++)  {
		
        char ch = st.charAt(i);
			
        int count = 0;
			
        for (int j = 0;
			 j < st.length ();
			 j++)  {
			
            if (st.charAt (i) == st.charAt (j))  {
				
                count++;
					 
            
				}
        
			}
        ar [i] = count;
			
    
		}
    for (int i = 0;
		 i < st.length ();
		 i++)  {
		
        char ch = st.charAt (i);
			
        int count = 0;
			
        for (int j = 0;
			 j < st.length ();
			 j++)  {
			
            if (ch == st.charAt (j))  {
				
                count++;
					
            
				}
        
			}
        if (count == 1)  {
			
            System.out.print (ch);
				
        
			} else  {
			
            System.out.print (ch + ""+ count);
				
        
			}
    
		}

	}


}