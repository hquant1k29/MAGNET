public class MainSeven  {

    public static void main(String[] args)  {
	
        JFrame frame = new JFrame ("Email Client");
		
        JPanel iconPanel = new JPanel ();
		
        JPanel grid = new JPanel (new GridLayout(3, 3));
		
        JButton sendButton = new JButton ("Send mail");
		
        JButton receiveButton = new JButton ("Receive mail");
		
        JButton draftButton = new JButton ("Draft");
		
        frame.getContentPane().add (iconPanel);
		
        iconPanel.add (sendButton);
		
        iconPanel.add (receiveButton);
		
        iconPanel.add (draftButton);
		
        grid.setBackground (Color.CYAN);
		
        frame.setLayout (new BorderLayout ());
		
        frame.getContentPane().add (grid, BorderLayout.CENTER);
		
        frame.getContentPane().add (iconPanel, BorderLayout.NORTH);
		
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
        frame.pack ();
		
        frame.setLocationRelativeTo (null);
		
        frame.setVisible(true);
		
    
	}

}
