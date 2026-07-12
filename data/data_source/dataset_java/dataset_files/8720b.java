public class GPTCloneBench  {

 public void add (View v)  {
	
    EditText first = findViewById (R.id.first);
		
    EditText second = findViewById (R.id.second);
		
    TextView result = findViewById (R.id.result);
		
    double r;
		
    if (TextUtils.isEmpty (first.getText ()))  {
		
        first.setError ("Input required");
			
    
		} else if (TextUtils.isEmpty (second.getText ()))  {
		
        second.setError ("A value needs to be provided");
			
    
		} else  {
		
        double s = Double.parseDouble (second.getText ());
			
        double f = Double.parseDouble (first.getText ());
			
        r = f + s;
			
        if ((int) r == (double) r)
            result.setText (String.valueOf ((int) r));
			
        else
            result.setText (String.valueOf (r));
			
    
		}

	}


}