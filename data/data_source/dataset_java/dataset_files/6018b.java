public class GPTCloneBench  {

public static void main (String [] args)  {
	
    JFrame frame = new JFrame ();
		
    frame.setTitle("Application Name");
		
    JPanel iconPanel = new JPanel ();
		
    JPanel grid = new JPanel (new FlowLayout ());
		
    JButton firewallButton = new JButton ();
		
    firewallButton.setName("Firewall");
		
    JButton networkButton = new JButton ();
		
    networkButton.setName("Network");
		
    JButton printerButton = new JButton ();
		
    printerButton.setName("Printer");
		
    frame.add (iconPanel);
		
    iconPanel.add (firewallButton);
		
    iconPanel.add (networkButton);
		
    iconPanel.add (printerButton);
		
    grid.setBackground (Color.GREEN);
		
    frame.setLayout (new GridLayout (1, 2, 3, 3));
		
    frame.add (grid);
		
    frame.add (iconPanel);
		
    frame.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		
    frame.pack ();
		
    frame.setLocationRelativeTo (null);
		
    frame.setVisible (true);
		

	}


}