public class GPTCloneBench  {

public static void main (String [] args)  {
	
    JFrame frame = new JFrame();
		
    frame.setTitle("New Message");
		
    frame.setSize(300,200);
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    JTextArea textArea = new JTextArea ();
		
    JScrollPane scrollPane = new JScrollPane(textArea);
		 
    frame.getContentPane().add(scrollPane);
		
    frame.setVisible(true);
		

	}


}