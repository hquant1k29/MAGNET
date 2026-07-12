public class GPTCloneBench  {

 public static void main (String [] args) {
	 
    int val = 0;
		 
    Scanner s = new Scanner (System.in);
		 
    System.out.print("Enter an integer number: ");
		 
    val = s.nextInt();
		 
    if (val <= 0) 
        System.out.print("Enter numbers greater than 0");
		 
    else  {
		 
        DigitToWord dtw = new DigitToWord();
			 
        System.out.print("After conversion number in words is :");
			 
        dtw.convert((val / 1000000000), " Hundred");
			 
        dtw.convert((val / 10000000) % 100, " crore");
			
        dtw.convert(((val / 100000) % 100), " lakh");
			
        dtw.convert(((val / 1000) % 100), " thousand");
			
        dtw.convert(((val / 100) % 10), " hundred");
			
        dtw.convert((val % 100), " ");
			
    
		} 

	} 


}