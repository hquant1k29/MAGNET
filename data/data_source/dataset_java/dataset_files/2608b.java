public class GPTCloneBench  {

public static void main (String ...a)  {
	
    System.out.print ("Enter the String");
		
    Scanner sc = new Scanner (System.in);
		
    String st = sc.nextLine ();
		
    int [] one_arr = new int [256];
		
    for (int i = 0;
		 i < st.length ();
		 i ++)  {
		
        one_arr [st.charAt (i)] = one_arr [st.charAt (i)] + 1;
			
    
		}
    for (int i = 0;
		 i < 256;
		 i ++)  {
		
        char ch = (char) i;
			
        if (one_arr [i] > 0)  {
			
            System.out.print (ch + "" + one_arr [i]);
				
        
			}
    
		}

	}


}