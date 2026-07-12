public class GPTCloneBench  {

public static void main (String [] args)  {
	
    JFrame frame = new JFrame("New Message");
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    JTextArea textArea = new JTextArea ();
		
    frame.getContentPane().add(new JScrollPane(textArea), BorderLayout.CENTER);
		
    frame.setPreferredSize(new Dimension(300,200));
		
    frame.pack();
		
    frame.setVisible(true);
		

	}


}