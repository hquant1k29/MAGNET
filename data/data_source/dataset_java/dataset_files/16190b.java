public class GPTCloneBench  {

 public static void main (String...a)  {
	
    System.out.print ("Enter the String:");
		
    Scanner sc = new Scanner (System.in);
		
    String st = sc.nextLine ();
		
    char [] chArray = st.toCharArray ();
		
    int [] intArray = new int [st.length ()];
		
    for (int i = 0;
		 i < st.length ();
		 i++)  {
		
        int count = 0;
			
        for (int j = 0;
			 j < st.length ();
			 j++)  {
			
            if (st.charAt (i) == chArray [j])  {
				
                count++;
					 
            
				}
        
			}
        intArray [i] = count;
			
    
		}
    for (int i = 0;
		 i < chArray.length;
		 i++)  {
		
        char ch = st.charAt (i);
			
        if (intArray [i] == 1)  {
			
            System.out.print (ch);
				
        
			} else  {
			
            System.out.print (ch + "" + intArray [i]);
				
        
			}
    
		}

	}


}