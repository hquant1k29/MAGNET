public class GPTCloneBench  {

 public void processRow(ResultSet rs) throws SQLException  {
	
    Long id = rs.getLong("CUSTOMER_ID");
		
    Customer customer = map.get(id);
		
    if(customer!=null && customer.getOrders()!=null)  {
		
        Order order = new Order();
			
        order.setId(rs.getLong("ORDER_ID"));
			
        customer.getOrders().add(order);
			
    
		}

	}


}