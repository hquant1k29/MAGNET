public class GPTCloneBench  {

 public static void main (String [] args) {
	 
    int counted = 0;
		 
    Scanner scanner = new Scanner (System.in);
		 
    System.out.print("Enter an integer number: ");
		 
    counted = scanner.nextInt();
		 
    if (counted <= 0) 
        System.out.print("Enter numbers greater than 0");
		 
    else  {
		 
        IntString ist = new IntString();
			 
        System.out.print("After conversion number in words is :");
			 
        ist.convert((counted / 1000000000), " Hundred");
			 
        ist.convert((counted / 10000000) % 100, " crore");
			
        ist.convert(((counted / 100000) % 100), " lakh");
			
        ist.convert(((counted / 1000) % 100), " thousand");
			
        ist.convert(((counted / 100) % 10), " hundred");
			
        ist.convert((counted % 100), " ");
			
    
		} 

	}


}