public class GPTCloneBench  {

public static void main (String [] args)  {
	
    JFrame.setDefaultLookAndFeelDecorated(true);
		
    JFrame frame = new JFrame("New Message");
		
    frame.setSize(300,200);
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    JTextArea textArea = new JTextArea ();
		
    JScrollPane scroll = new JScrollPane (textArea, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		
    frame.add(scroll);
		
    frame.setVisible(true);
		
    frame.setResizable(false);
		

	}


}