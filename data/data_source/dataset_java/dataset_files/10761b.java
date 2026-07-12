public class GPTCloneBench  {

public static void main (String [] args)  {
	
    JFrame frame = new JFrame ("New Message");
		
    frame.setBounds(200, 300, 300, 200);
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    JTextArea textArea = new JTextArea ();
		
    frame.getContentPane().add(textArea);
		
    frame.setVisible(true);
		

	}


}