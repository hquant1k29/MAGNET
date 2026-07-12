public class GPTCloneBench  {

private static void createAndShowGUI ()  {
	
    final JFrame frame = new JFrame ();
		
    frame.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		
    frame.setLayout (new BorderLayout ());
		
    JPanel panel = new JPanel ();
		
    JButton button = new JButton ();
		
    button.setText ("Stop");
		
    button.addActionListener (new ActionListener ()  {
		
        public void actionPerformed (ActionEvent e)  {
			
            frame.dispose ();
				
        
			}
    
		});
		
    panel.add (button);
		
    frame.add (panel, BorderLayout.NORTH);
		
    frame.pack ();
		
    frame.setLocationRelativeTo (null);
		
    frame.setVisible (true);
		

	}


}