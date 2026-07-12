public class GPTCloneBench  {

 public void processRow(ResultSet rs) throws SQLException  {
	
    Long id = rs.getLong("CUSTOMER_ID");
		
    Customer customer = map.get(id);
		
    if(customer != null) {
		
        Object[] orderListArray = customer.getOrders().toArray();
			
        List ordersList = Arrays.asList(orderListArray);
			
        Order order = new Order(rs.getLong("ORDER_ID"));
			
        ordersList.add(order);
			
        customer.setOrders(ordersList);
			
    
		}

	}


}