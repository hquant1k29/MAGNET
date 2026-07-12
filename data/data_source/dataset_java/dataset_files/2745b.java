public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    double rate = 0;
		
    CurrencyConverter f = new CurrencyConverter ();
		
    f.print ();
		
    System.out.print ("Choose input currency: ");
		
    Scanner sc = new Scanner (System.in);
		
    int choice = sc.nextInt ();
		
    if (choice < 1 || choice > 12)  {
		
        System.out.println ("Error. Currency not supported.");
			
        sc.close ();
			
        return;
			
    
		}
    System.out.print ("Select the desired output currency: ");
		
    int output = sc.nextInt ();
		
    Currency first = Currency.values () [choice - 1];
		
    Currency second = Currency.values () [output - 1];
		
    System.out.printf ("Enter the input amount in " + first.getFullName () + ": ");
		
    double input = sc.nextDouble ();
		
    if (choice == output) System.out.println ("No conversion required, same currencies specified.");
		
    rate = (input * first.getRate ()) / second.getRate ();
		
    System.out.print ("The conversion of " + first.toString () + " to " + second.toString () + " = " + rate);
		
    sc.close ();
		

	}


}