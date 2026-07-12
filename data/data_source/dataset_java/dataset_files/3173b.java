public class GPTCloneBench  {

 public static void main (String [] args) {
	 
    int number = 0;
		 
    Scanner scanner4 = new Scanner (System.in);
		 
    System.out.print("Enter an integer number: ");
		 
    number = scanner4.nextInt();
		 
    if (number <= 0) 
        System.out.print("Enter numbers greater than 0");
		 
    else  {
		 
        IntWordConverter iwc = new IntWordConverter();
			 
        System.out.print("After conversion number in words is :");
			 
        iwc.convert((number / 1000000000), " Hundred");
			 
        iwc.convert((number / 10000000) % 100, " crore");
			
        iwc.convert(((number / 100000) % 100), " lakh");
			
        iwc.convert(((number / 1000) % 100), " thousand");
			
        iwc.convert(((number / 100) % 10), " hundred");
			
        iwc.convert((number % 100), " ");
			
    
		} 

	}


}