public class GPTCloneBench  {

public void add(View v)  {
	
    EditText first = findViewById(R.id.first);
		
    EditText second = findViewById(R.id.second);
		
    TextView result = findViewById(R.id.result);
		
    if (first.getText().toString().isEmpty()) first.setError("This field can't be empty");
		
    else if (second.getText().toString().isEmpty()) second.setError("This field can't be empty");
		
    else result.setText("" + (Double.parseDouble(first.getText().toString()) + Double.parseDouble(second.getText().toString())));
		

	}


}