public class GPTCloneBench  {

public static void main (String [] args)  {
	
    JFrame frame = new JFrame ("Application Name");
		
    JPanel panelOne = new JPanel ();
		
    JPanel panelTwo = new JPanel (new FlowLayout ());
		
    JButton firewallButton = new JButton ("Firewall");
		
    JButton networkButton = new JButton ("Network");
		
    JButton printerButton = new JButton ("Printer");
		
    frame.add (panelOne);
		
    panelOne.add (firewallButton);
		
    panelOne.add (networkButton);
		
    panelOne.add (printerButton);
		
    panelTwo.setBackground (Color.GREEN);
		
    frame.setLayout (new GridLayout (1, 2, 3, 3));
		
    frame.add (panelTwo);
		
    frame.add (panelOne);
		
    frame.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		
    frame.pack ();
		
    frame.setLocationRelativeTo (null);
		
    frame.setVisible (true);
		

	}


}