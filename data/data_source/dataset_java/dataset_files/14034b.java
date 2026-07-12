public class Main  {

    public static void main (String args [])  {
	
        Scanner myScan = new Scanner (System.in);
		
        System.out.print ("Enter a String : ");
		
        String myStr = myScan.nextLine ();
		
        int strLength = myStr.length ();
		
        for (char myChar1 = 'A';
		 myChar1 <= 'z';
		 myChar1 ++)  {
		
            for (char myChar2 = 'A';
			 myChar2 <= 'z';
			 myChar2 ++)  {
			
                String s = new String (new char []  {
				myChar1, myChar2
				});
				
                int count = 0;
				
                for (int j = 0;
				 j < strLength - 1;
				 j ++)  {
				
                    String subS = myStr.substring (j, j + 2);
					
                    if (s.equals (subS))  {
					
                        count ++;
						
                    
					}
                
				}
                if (count > 0)  {
				
                    System.out.println ("" + s + ": " + count);
					
                
				}
            
			}
        
		}
    
	}

}
