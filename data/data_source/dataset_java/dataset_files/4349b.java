public class GPTCloneBench  {

 public static final void main (String...args)  {
	
    Node tree = new Node ();
		
    tree.value = "config";
		
    Node [] n =  {
		new Node (), new Node ()
		};
    tree.nodes = n;
		
    tree.nodes [0].value = "under-left";
		
    tree.nodes [1].value = "over-rightish-leaf";
		
    Node [] nn =  {
		new Node ()
		};
    tree.nodes [0].nodes = nn;
		
    tree.nodes [0].nodes [0].value = "true-leftish-leaf";
		
    System.out.println (Arrays.toString (list (tree, args [0]).toArray ()));
		

	}


}