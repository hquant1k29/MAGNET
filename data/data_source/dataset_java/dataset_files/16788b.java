public class GPTCloneBench  {

private String getUsername(Context context, String phone)  {
	
    String username = "";
		
    String uriData = Uri.encode(phone);
		
    Uri uri = Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, uriData);
		
    Cursor cr = context.getContentResolver().query(uri, new String[] {
		ContactsContract.PhoneLookup.DISPLAY_NAME
		}, null, null, null);
		
    while(cr.moveToNext()) username = cr.getString(cr.getColumnIndex(ContactsContract.PhoneLookup.DISPLAY_NAME));
		
    cr.close();
		
    return username;
		

	}


}