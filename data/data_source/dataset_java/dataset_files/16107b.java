public class GPTCloneBench  {

private String getContactDetails(Context context, String number)  {
	
    String contactName = "";
		
    Uri uri = Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(number));
		
    Cursor cursor = context.getContentResolver().query(uri, new String[] {
		ContactsContract.PhoneLookup.DISPLAY_NAME
		}, null, null, null);
		
    if(cursor.moveToFirst()) contactName = cursor.getString(0);
		
    cursor.close();
		
    return contactName;
		

	}


}