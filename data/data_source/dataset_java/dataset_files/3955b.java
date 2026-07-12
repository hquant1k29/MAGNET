public class GPTCloneBench  {

 public static final void main (String...args)  {
	
    Node tree = new Node ();
		
    tree.value = "originar";
		
    Node [] n =  {
		new Node (), new Node ()
		};
    tree.nodes = n;
		
    tree.nodes [0].value = "downright";
		
    tree.nodes [1].value = "upside-leaf";
		
    Node [] nn =  {
		new Node ()
		};
    tree.nodes [0].nodes = nn;
		
    tree.nodes [0].nodes [0].value = "reaching-leftish-leaf";
		
    System.out.println (Arrays.toString (list (tree, args [0]).toArray ()));
		

	}


}