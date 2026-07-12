public class GPTCloneBench  {

public static void main (String [] args)  {
	
    JFrame frame = new JFrame("New Message");
		
    frame.setSize(300,200);
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    JTextArea textArea = new JTextArea();
		
    textArea.setBorder(BorderFactory.createTitledBorder("Message"));
		
    frame.add(textArea);
		
    frame.setVisible(true);
		

	}


}