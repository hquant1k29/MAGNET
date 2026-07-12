public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner input = new Scanner(System.in);
		
    System.out.println("How many items do you want?");
		
    int number = userNumberInput(input);
		
    Supermarket supermarket = new Supermarket(number);
		
    addItemTo(supermarket, input);
		
    input.close();
		
    System.out.println(supermarket.toString());
		

	}


}