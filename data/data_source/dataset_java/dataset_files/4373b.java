public class GPTCloneBench  {

 public static void main (String [] args)  {
	 
    Node root = null;
		 
    Scanner input = new Scanner (System.in);
		 
    int op = 0;
		 
    while (op != 6)  {
		 
        System.out.println("Enter Option:\n1:Insert Front 2:Delete Front 3:Insert Rear 4:Delete Rear 5:Display List 6:Exit");
			 
        op = input.nextInt();
			 
        switch (op)  {
			 
            case 1: 
                System.out.println("Enter Value: ");
				 
                int val = input.nextInt();
				 
                root = insertNodeFront(val, root);
				 
                display(root);
				 
                break;
				 
            case 2: 
                root = removeNodeFront(root);
				 
                display(root);
				 
                break;
				 
            case 3: 
                System.out.println("Enter Value: ");
				 
                val = input.nextInt();
				 
                root = insertNodeRear(val, root);
				 
                display(root);
				 
                break;
				 
            case 4: 
               root = removeNodeRear(root);
				 
                display(root);
				 
                break;
				 
            case 5: 
                display(root);
				 
                break;
				 
            default: 
                System.out.println("Invalid Option");
				 
                break;
				 
        
			} 
    
		} 
    System.out.println("Exited!!!");
		 
    input.close();
		 

	}


}