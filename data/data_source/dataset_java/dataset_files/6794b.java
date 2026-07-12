public class GPTCloneBench  {

 public void run ()  {
	JMenuBar menuBar = new JMenuBar();
		
    JMenu menu = new JMenu("Main Menu");
		
    JMenuItem menuItem1 = new JMenuItem("Option 1");
		
    JMenuItem menuItem2 = new JMenuItem("Option 2");
		
    menu.add(menuItem1);
		
    menu.add(menuItem2);
		
    menu.addSeparator();
		
    JMenu gridMenu = new JMenu("Grid Menu");
		
    gridMenu.getPopupMenu().setLayout(new GridLayout(2,2));
		
    gridMenu.add(new JMenuItem("Top Left"));
		
    gridMenu.add(new JMenuItem("Top Right"));
		
    gridMenu.add(new JMenuItem("Bottom Left"));
		
    gridMenu.add(new JMenuItem("Bottom Right"));
		
    menu.add(gridMenu);
		
    JFrame frame = new JFrame("Menus");
		
    frame.setJMenuBar(menuBar);
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    frame.pack();
		
    frame.setVisible(true);
		

	}


}