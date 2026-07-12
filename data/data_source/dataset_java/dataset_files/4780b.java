public class GPTCloneBench  {

 public static void main (String...a)  {
	
    System.out.print ("Provide a string: ");
		
    Scanner sc = new Scanner (System.in);
		
    String st = sc.nextLine ();
		
    int [] nums = new int [256];
		
    for (int i = 0;
		 i < st.length();
		 i++)  {
		
        nums[st.charAt(i)]++;
			
    
		}
    for (int i = 0;
		 i < 256;
		 i++)  {
		
        char ch = (char) i;
			
        if (nums[i] > 0)  {
			
            if (nums[i] == 1)  {
				
                System.out.print(ch);
					
            
				} else  {
				
                System.out.print(ch + "" + nums[i]);
					
            
				}
        
			}
    
		}

	}


}