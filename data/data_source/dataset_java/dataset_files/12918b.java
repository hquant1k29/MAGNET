public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner scan = new Scanner(System.in);
		
    int n = getInt(scan, "Enter How Many Items: ");
		
    Pantry pantry = new Pantry(n);
		
    getItemsForPantry(pantry, scan);
		
    scan.close();
		
    System.out.println(pantry.toString());
		

	}


}