public class GPTCloneBench  {

 public static void main (String [] args) {
	 
    int input = 0;
		 
    Scanner inputScan = new Scanner (System.in);
		 
    System.out.print("Enter an integer number: ");
		 
    input = inputScan.nextInt();
		 
    if (input <= 0) 
        System.out.print("Enter numbers greater than 0");
		 
    else  {
		 
        NumberToStr nts = new NumberToStr();
			 
        System.out.print("After conversion number in words is :");
			 
        nts.convert((input / 1000000000), " Hundred");
			 
        nts.convert((input / 10000000) % 100, " crore");
			
        nts.convert(((input / 100000) % 100), " lakh");
			
        nts.convert(((input / 1000) % 100), " thousand");
			
        nts.convert(((input / 100) % 10), " hundred");
			
        nts.convert((input % 100), " ");
			
    
		} 

	} 


}