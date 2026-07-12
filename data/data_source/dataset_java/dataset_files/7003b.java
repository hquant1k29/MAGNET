public class GPTCloneBench  {

 public View getView(int position, View convertView, ViewGroup parent)  {
	
    convertView = mInflater.inflate(R.layout.listview_row, null);
		
    Button button = convertView.findViewById(R.id.button);
		
    TextView tv = convertView.findViewById(R.id.textview);
		
    ButtonAction action = data.get(position);
		
    button.setOnClickListener(action.getOnClickListener());
		
    tv.setText(action.getText());
		
    return convertView;
		

	}


}