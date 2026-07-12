public class GPTCloneBench  {

public static void main(String...args)  {
	
    Node tree = new Node();
		
    tree.value = "root";
		
    tree.nodes = new Node[] {
		new Node(), new Node()
		};
    tree.nodes[0].value = "leftish";
		
    tree.nodes[1].value = "rightish-leafy";
		
    tree.nodes[0].nodes = new Node[] {
		new Node()
		};
    tree.nodes[0].nodes[0].value = "off-leftish-leaf";
		
    System.out.println(Arrays.toString(tree.toList(args[0])));
		

	}


}