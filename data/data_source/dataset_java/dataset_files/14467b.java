public class GPTCloneBench  {

  public void processRow (ResultSet rs) throws SQLException  {
	
    long customerId = rs.getLong ("CUSTOMER_ID");
		
    Customer customer = map.get (customerId);
		 
    if(customer != null)  {
		
        if(customer.getOrders() == null)  {
			
            customer.setOrders(new ArrayList < Order > ());
				
        
			}
        long orderId = rs.getLong ("ORDER_ID");
			
        Order order = new Order (orderId);
			
        customer.getOrders().add(order);
			
    
		}

	}


}