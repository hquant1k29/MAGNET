public class GPTCloneBench  {

 public static void main (String [] args) {
	 
    int n = 0;
		 
    Scanner sc = new Scanner (System.in);
		 
    System.out.print("Enter an integer number: ");
		 
    n = sc.nextInt();
		 
    if (n <= 0) 
        System.out.print("Enter numbers greater than 0");
		 
    else  {
		 
        NumberToWords ntw = new NumberToWords();
			 
        System.out.print("After conversion number in words is :");
			 
        ntw.convertToWords((n / 1000000000), " Hundred");
			 
        ntw.convertToWords((n / 10000000) % 100, " crore");
			
        ntw.convertToWords(((n / 100000) % 100), " lakh");
			
        ntw.convertToWords(((n / 1000) % 100), " thousand");
			
        ntw.convertToWords(((n / 100) % 10), " hundred");
			
        ntw.convertToWords((n % 100), " ");
			
    
		} 

	} 


}