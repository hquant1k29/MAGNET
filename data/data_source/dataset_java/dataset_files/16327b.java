public class GPTCloneBench  {

public static void main (String [] args)  {
	
    JFrame frame = new JFrame("New Message");
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    JTextArea textArea = new JTextArea ();
		
    textArea.setEditable(false);
		
    JScrollPane scrollPane = new JScrollPane(textArea);
		 
    frame.getContentPane().add(scrollPane, BorderLayout.CENTER);
		
    frame.setSize(300,200);
		
    frame.setVisible(true);
		

	}


}