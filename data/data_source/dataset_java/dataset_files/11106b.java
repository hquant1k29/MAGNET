public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner scan = new Scanner(System.in);
		
    int numItems = askForItemsNumber(scan);
		
    Store store = new Store(numItems);
		
    fillStore(store,scan);
		
    scan.close();
		
    System.out.println(store.summary());
		

	}


}