public class GPTCloneBench  {

public static void main (String [] args)  {
	
    JFrame frame = new JFrame("New Message");
		
    frame.setSize(300, 200);
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    frame.setLayout(new FlowLayout());
		
    JTextArea textArea = new JTextArea();
		
    textArea.setPreferredSize(new Dimension(250, 150));
		
    frame.add(textArea);
		
    frame.setVisible(true);
		

	}


}