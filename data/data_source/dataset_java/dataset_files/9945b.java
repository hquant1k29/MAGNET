public class GPTCloneBench  {

public static void main(String[] args)  {
	
    JFrame frame = new JFrame("Demo");
		
    frame.setLayout(new GridBagLayout());
		
    JLabel label = new JLabel("Message");
		
    JTextArea textArea = new JTextArea(5, 20);
		
    GridBagConstraints cons = new GridBagConstraints();
		
    cons.gridx = 0;
		
    cons.gridy = 0;
		
    frame.add(label, cons);
		
    cons.gridy = 1;
		
    frame.add(textArea, cons);
		
    frame.setSize(300, 200);
		
    frame.setVisible(true);
		

	}


}