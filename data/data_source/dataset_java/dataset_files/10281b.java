public class GPTCloneBench  {

 public static void main (String...a)  {
	
    System.out.print ("Enter the String:");
		
    Scanner sc = new Scanner (System.in);
		
    String st = sc.nextLine ();
		
    Set<Character> set = new HashSet<Character>();
		
    int [] ar = new int [st.length ()];
		
    for (int i = 0;
		 i < st.length ();
		 i++)  {
		
        if (!set.contains (st.charAt (i)))  {
			
            set.add (st.charAt (i));
				
            ar [i]++;
				
            for (int j = i + 1;
				 j < st.length ();
				 j++)  {
				
                if (st.charAt (i) == st.charAt (j))  {
					
                    ar [i]++;
						
                
					}
            
				}
        
			}
    
		}
    for (int i = 0;
		 i < set.size ();
		 i++)  {
		
        char ch = st.charAt (i);
			
        if (ar [i] == 1)  {
			
            System.out.print (ch);
				
        
			} else  {
			
            System.out.print (ch + "" + ar [i]);
				
        
			}
    
		}

	}


}