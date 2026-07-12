public class GPTCloneBench  {

 public static void main (String [] args)  {
	
JFrame frame = new JFrame ("Application Name");
		
JPanel grid = new JPanel(new GridLayout(2, 2));
		
JButton firewallButton = new JButton ("Firewall");
		
JButton networkButton = new JButton ("Network");
		
JButton printerButton = new JButton ("Printer");
		
grid.add(firewallButton);
		
grid.add(networkButton);
		
grid.add(printerButton);
		
grid.setBackground(Color.GREEN);
		
frame.add(grid);
		
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
frame.pack();
		
frame.setLocationRelativeTo(null);
		
frame.setVisible(true);
		

	}


}