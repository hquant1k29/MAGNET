public class GPTCloneBench  {

public static final void main (String...args)  {
	
    Node tree = new Node ();
		
    tree.value = "root";
		
    Node [] n =  {
		new Node (), new Node ()
		};
    tree.links = n;
		
    tree.links [0].value = "leftish";
		
    tree.links [1].value = "rightish-leafy";
		
    Node [] nn =  {
		new Node ()
		};
    tree.links [0].links = nn;
		
    tree.links [0].links [0].value = "off-leftish-leaf";
		
    System.out.println (Arrays.toString (list (tree, args [0]).toArray ()));
		

	}


}