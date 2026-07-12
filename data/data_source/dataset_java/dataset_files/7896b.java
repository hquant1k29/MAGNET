public class GPTCloneBench  {

public static void main (String [] args)  {
	
   Scanner input = new Scanner (System.in);
		
   String value;
		
   while (true)  {
		
       value = JOptionPane.showInputDialog("Enter a binary number: ");
			
       if (value.equals ("-1")) break;
			
       System.out.println (Integer.parseInt (value, 2));
			
   
		}
   System.out.println ("All set !");
		

	}


}