public class GPTCloneBench  {

private String getKeyContactName(Context context, String number)  {
	
    String name = null;
		
    Uri uri = Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(number));
		
    String[] projection =  {
		 ContactsContract.PhoneLookup.DISPLAY_NAME 
		};
    Cursor cursor = context.getContentResolver().query(uri, projection, null, null, null);
		
    if(cursor != null)  {
		
        if(cursor.moveToFirst())  {
			
            name = cursor.getString(0);
				
            cursor.close();
				
        
			}
    
		}
    return name;
		

	}


}