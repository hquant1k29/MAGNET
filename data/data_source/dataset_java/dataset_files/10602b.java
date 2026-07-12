public class GPTCloneBench  {

 public void processRow(ResultSet rs) throws SQLException  {
	
    Customer customer = map.get(rs.getLong("CUSTOMER_ID"));
		
    if(customer!=null)  {
		
        Order order = new Order(rs.getLong("ORDER_ID"));
			
        customer.getOrders().add(order);
			
    
		}

	}


}