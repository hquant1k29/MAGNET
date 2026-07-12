public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner scanner = new Scanner(System.in);
		
    int count = getNumber(scanner, "Enter How Many Items: ");
		
    Cart cart = new Cart(count);
		
    populateCart(cart, scanner);
		
    scanner.close();
		
    System.out.println(cart.toString());
		

	}


}