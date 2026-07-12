public class GPTCloneBench  {

 public static void main (String [] args)  {
	
JFrame frame = new JFrame ("Application Name");
		
JPanel iconPanel = new JPanel (new FlowLayout());
		
JPanel grid = new JPanel (new BorderLayout());
		
JButton firewallButton = new JButton ("Firewall");
		
JButton networkButton = new JButton ("Network");
		
JButton printerButton = new JButton ("Printer");
		
iconPanel.add(firewallButton);
		
iconPanel.add(networkButton);
		
iconPanel.add(printerButton);
		
grid.add(iconPanel, BorderLayout.NORTH);
		
frame.add(grid);
		
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
frame.pack();
		
frame.setLocationRelativeTo(null);
		
frame.setVisible(true);
		

	}


}