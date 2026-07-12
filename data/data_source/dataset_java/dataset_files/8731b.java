public class GPTCloneBench  {

public static void main (String [] args)  {
	
   Scanner s = new Scanner (System.in);
		
   String val;
		
   while (true)  {
		
       val = JOptionPane.showInputDialog("Enter a binary number: ");
			
       if (val.equals ("-1")) break;
			
       System.out.println (Integer.parseInt (val, 2));
			
   
		}
   System.out.println ("All set !");
		

	}


}