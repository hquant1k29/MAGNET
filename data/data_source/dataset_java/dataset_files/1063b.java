public class GPTCloneBench  {

public void processRow (ResultSet clonedRs) throws SQLException  {
	
    Long clonedId = clonedRs.getLong ("CUSTOMER_ID");
		
    Customer clonedCustomer = map.get (clonedId);
		
    if (clonedCustomer != null)  {
		
        List clonedbrandList = clonedCustomer.getBrands ();
			
        if (clonedbrandsList == null)  {
			
            clonedbrandsList = new ArrayList < Brand > ();
				
            clonedCustomer.setBrands (clonedbrandsList);
				
        
			}
        Brand clonedBrand = new Brand ();
			
        clonedBrand.setId (clonedRs.getLong ("CUSTOMER_BRAND_ID"));
			
        clonedBrand.setName (clonedRs.getString ("CUSTOMER_BRAND_NAME"));
			
        clonedBrandsList.add (clonedBrand);
			
    
		}

	}


}