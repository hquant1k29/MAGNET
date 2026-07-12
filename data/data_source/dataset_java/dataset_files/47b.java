public class GPTCloneBench  {

public static void main (String...a)  {
	
    System.out.print ("Enter the String");
		
    Scanner sc = new Scanner (System.in);
		
    String st = sc.nextLine ();
		
    int [] ar = new int [256];
		
    for (int i = 0;
		
    i < st.length ();
		 i ++)  {
		
        ar [st.charAt (i)] = ar [st.charAt (i)] + 1;
			
    
		}
    for (int j = 0;
		
    j < 256;
		 j ++)  {
		
        char ch = (char) j;
			
        if (ar [j] > 0)  {
			
            if (ar [j] == 1)  {
				
                System.out.print (ch);
					
            
				} else  {
				
                System.out.print (ch + "" + ar [j]);
					
            
				}
        
			}
    
		}

	}


}