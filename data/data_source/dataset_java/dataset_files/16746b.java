public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner scan = new Scanner(System.in);
		
    int numOfItems = validateNumber(scan, "Enter How Many Items: ");
		
    Basket basket = new Basket(numOfItems);
		
    addItemsToBasket(basket, scan);
		
    scan.close();
		
    System.out.println(basket.toString());
		

	}


}