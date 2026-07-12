public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner scan = new Scanner(System.in);
		
    System.out.print("Enter number of Items: ");
		
    int numOfItems = awaitInput(scan);
		
    ShoppingCart shoppingCart = new ShoppingCart(numOfItems);
		
    populateCart(scan, shoppingCart);
		
    scan.close();
		
    System.out.println(shoppingCart.cartSummary());
		

	}


}