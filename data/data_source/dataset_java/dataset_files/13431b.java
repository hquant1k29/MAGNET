public class GPTCloneBench  {

public static void main (String [] args)  {
	
   Scanner input = new Scanner (System.in);
		
   Optional<String> binaryNumber;
		
   while (true)  {
		
       System.out.println ("Enter a binary number: ");
			
       binaryNumber = Optional.ofNullable(input.nextLine());
			
       if (binaryNumber.get().equals ("-1")) break;
			
       System.out.println (Integer.parseInt (binaryNumber.get(), 2));
			
   
		}
   System.out.println ("All set !");
		

	}


}