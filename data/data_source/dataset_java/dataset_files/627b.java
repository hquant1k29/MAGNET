public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int days;
		
    int stock;
		
    Scanner kb = new Scanner (System.in);
		
    System.out.print ("How many days will this data include? ");
		
    days = kb.nextInt ();
		
    System.out.print ("Starting stock points? ");
		
    stock = kb.nextInt ();
		
    days = validationFunc (days, kb);
		
    tableOutput (days, stock);
		

	}


}