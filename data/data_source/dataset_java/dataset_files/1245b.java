public class GPTCloneBench  {

 public static void main (String [] args) {
	 
    int key = 0;
		 
    Scanner scanner1 = new Scanner (System.in);
		 
    System.out.print("Enter an integer number: ");
		 
    key = scanner1.nextInt();
		 
    if (key <= 0) 
        System.out.print("Enter numbers greater than 0");
		 
    else  {
		 
        IntWords iw = new IntWords();
			 
        System.out.print("After conversion number in words is :");
			 
        iw.getWords((key / 1000000000), " Hundred");
			 
        iw.getWords((key / 10000000) % 100, " crore");
			
        iw.getWords(((key / 100000) % 100), " lakh");
			
        iw.getWords(((key / 1000) % 100), " thousand");
			
        iw.getWords(((key / 100) % 10), " hundred");
			
        iw.getWords((key % 100), " ");
			
    
		} 

	} 


}