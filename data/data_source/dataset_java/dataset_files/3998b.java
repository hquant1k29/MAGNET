public class GPTCloneBench  {

 public static void main(String[] args)  {
	 
	Node root = null;
		
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		 
    int op = 0;
		 
    while (op != 6)
     {
		 
        try
         {
			 
            System.out.println("Enter Option:\n1:Insert Front 2:Delete Front 3:Insert Rear 4:Delete Rear 5:Display List 6:Exit");
				 
            op = Integer.parseInt(br.readLine());
				 
            switch (op)
             {
				 
                case 1: 
                    System.out.println("Enter Value: ");
					 
                    int val = Integer.parseInt(br.readLine());
					 
                    root = insertNodeFront(val, root);
					 
                    display(root);
					 
                    break;
					 
                case 2: 
                    root = removeNodeFront(root);
					 
                    display(root);
					 
                    break;
					 
                case 3: 
                    System.out.println("Enter Value: ");
					 
                    val = Integer.parseInt(br.readLine());
					 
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
        catch (Exception e)
         {
			 
            e.printStackTrace();
				 
        
			} 
    
		} 
    System.out.println("Exited!!!");
		 
    try
     {
		 
        br.close ();
			 
    
		} 
    catch (IOException e)
     {
		 
        e.printStackTrace();
			 
    
		} 

	}


}