public class GPTCloneBench  {

public static void main (String...a)  {
	
    System.out.println ("Enter the String");
		
    Scanner sc = new Scanner (System.in);
		
    String st = sc.nextLine ();
		
    int [] ar = new int [256];
		
    for (int i = 0;
		
    i < st.length ();
		 i ++)  {
		
        ar [st.charAt (i)] = ar [st.charAt (i)] + 1;
			
    
		}
    for (int i = 0;
		
    i < 256;
		 i ++)  {
		
        if (ar [i] > 0)  {
			
            char ch = (char) i;
				
            System.out.print (ch);
				
            if (ar [i] != 1) System.out.print (ar [i]);
				
        
			}
    
		}

	}


}