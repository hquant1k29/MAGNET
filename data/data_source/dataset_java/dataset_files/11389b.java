public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner input = new Scanner(System.in);
		
    System.out.println("Enter the number of supermarket items: ");
		
    int num = retrieveNumber(input);
		
    ItemList itemList = new ItemList(num);
		
    addItems(itemList, input);
		
    input.close();
		
    System.out.println(itemList.toString());
		

	}


}