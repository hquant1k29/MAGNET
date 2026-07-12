public class GPTCloneBench  {

 public static void main (String [] args) {
	 
    int num = 0;
		 
    Scanner in = new Scanner (System.in);
		 
    System.out.print("Enter an integer number: ");
		 
    num = in.nextInt();
		 
    if (num <= 0) 
        System.out.print("Enter numbers greater than 0");
		 
    else  {
		 
        NumToWords nw = new NumToWords();
			 
        System.out.print("After conversion number in words is :");
			 
        nw.wordify((num / 1000000000), " Hundred");
			 
        nw.wordify((num / 10000000) % 100, " crore");
			
        nw.wordify(((num / 100000) % 100), " lakh");
			
        nw.wordify(((num / 1000) % 100), " thousand");
			
        nw.wordify(((num / 100) % 10), " hundred");
			
        nw.wordify((num % 100), " ");
			
    
		} 

	}


}