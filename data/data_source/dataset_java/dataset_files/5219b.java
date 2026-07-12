public class GPTCloneBench  {

public void processRow (ResultSet rs) throws SQLException  {
	
    Long id = rs.getLong ("ID_CUSTOMER");
		
    Customer customer = map.get (id);
		
    if (customer != null)  {
		
        List<Brand> brands = customer.getBrands ();
			
        if (brands == null)  {
			
            brands = new ArrayList<Brand> ();
				
            customer.setBrands (brands);
				
        
			}
        Brand brand = new Brand ();
			
        brand.setId (rs.getLong ("ID_CUSTOMER_BRAND"));
			
        brand.setName (rs.getString ("NAME_CUSTOMER_BRAND"));
			
        brands.add (brand);
			
    
		}

	}


}