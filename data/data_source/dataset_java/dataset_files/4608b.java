public class GPTCloneBench  {

 public static void main(String...a)  {
	
    System.out.print ("Please input a string: ");
		
    Scanner sc = new Scanner(System.in);
		
    String st = sc.nextLine();
		
    int[] charArray = new int[256];
		
    for (int i = 0;
		 i < st.length();
		 i++)  {
		
        charArray[st.charAt(i)]++;
			
     
		}
     for (int i = 0;
		 i < 256;
		 i++)  {
		
         char ch = (char) i;
			
         if (charArray[i] > 0)  {
			
             if (charArray[i] == 1)  {
				
                 System.out.print(ch);
					
             
				} else  {
				
                 System.out.print(ch + "" + charArray[i]);
					
             
				}
         
			}
     
		}
 
	}


}