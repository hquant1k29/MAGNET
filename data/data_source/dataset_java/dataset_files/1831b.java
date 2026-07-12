public class GPTCloneBench  {

 public static void main (String [] args)  {
	
JFrame frame = new JFrame ("Application Name");
		
JPanel iconPanel = new JPanel ();
		
JPanel grid = new JPanel (new GridBagLayout());
		
JButton firewallButton = new JButton ("Firewall");
		
JButton networkButton = new JButton ("Network");
		
JButton printerButton = new JButton ("Printer");
		
iconPanel.add(firewallButton);
		
iconPanel.add(networkButton);
		
iconPanel.add(printerButton);
		
GridBagConstraints c = new GridBagConstraints();
		
c.gridx=0;
		
c.gridy=0;
		
grid.add(iconPanel, c);
		
frame.add(grid);
		
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
frame.pack();
		
frame.setLocationRelativeTo(null);
		
frame.setVisible(true);
		

	}


}