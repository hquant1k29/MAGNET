public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner s = new Scanner (System.in);
		
    int n = getNum(s, "Enter How Many Items: ");
		
    Bag bag = new Bag(n);
		
    addToBag(bag,s);
		
    s.close();
		
    System.out.println(bag.toString());
		

	}


}