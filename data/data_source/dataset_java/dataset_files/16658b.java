public class GPTCloneBench  {

private static void createAndShowGUI ()  {
	
    final JFrame frame = new JFrame ();
		
    frame.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		
    JPanel panel = new JPanel ();
		
    JButton button = new JButton ("Click me!");
		
    button.addActionListener (e -> JOptionPane.showMessageDialog (frame, "Button clicked!"));
		
    panel.add (button);
		
    frame.add (panel);
		
    frame.pack ();
		
    frame.setLocationRelativeTo (null);
		
    frame.setVisible (true);
		

	}


}