public class GPTCloneBench  {

protected void onCreate(Bundle savedInstanceState)  {
	
    super.onCreate(savedInstanceState);
		
    setContentView(R.layout.activity_main);
		
    Window window = this.getWindow();
		
    window.addFlags(WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD);
		
    window.addFlags(WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED);
		
    window.addFlags(WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON);
		
    TextView txtMessage = findViewById(R.id.txtMesssage);
		
    Button[] buttons = new Button[6];
		
    for (int i = 0;
		 i < 6;
		 i++)  {
		
         buttons[i] = findViewById(getResources().getIdentifier("block" + (i+1), "id",
        getPackageName()));
			
         buttons[i].setOnClickListener(view -> yourMethod());
			
    
		}

	}


}