public class GPTCloneBench  {

 public View getView(int position, View convertView, ViewGroup parent)  {
	
    convertView = mInflater.inflate(R.layout.listview_row, null);
		
    ImageButton imageButton = convertView.findViewById(R.id.imageButton);
		
    TextView tv6 = convertView.findViewById(R.id.textView6);
		
    ImageButtonItem imageButtonItem = data.get(position);
		
    imageButton.setImageResource(imageButtonItem.getImageResource());
		
    tv6.setText(imageButtonItem.getText());
		
    return convertView;
		

	}


}