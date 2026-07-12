public class GPTCloneBench  {

 public static void main (String [] args)  {
	
JFrame frame = new JFrame ("Application Name");
		
JPanel iconPanel = new JPanel (new BoxLayout(iconPanel, BoxLayout.LINE_AXIS));
		
JButton firewallButton = new JButton ("Firewall");
		
JButton networkButton = new JButton ("Network");
		
JButton printerButton = new JButton ("Printer");
		
iconPanel.add(firewallButton);
		
iconPanel.add(networkButton);
		
iconPanel.add(printerButton);
		
frame.add(iconPanel);
		
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
frame.pack();
		
frame.setLocationRelativeTo(null);
		
frame.setVisible(true);
		

	}


}