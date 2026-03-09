package model;


public class OrderDetail {
   private int id;
   private int orderId;
   private int eventId;
   private int quantity;
   private double price;
   private double subtotal;


   public OrderDetail() {
   }


   public OrderDetail(int orderId, int eventId, int quantity, double price, double subtotal) {
       this.orderId = orderId;
       this.eventId = eventId;
       this.quantity = quantity;
       this.price = price;
       this.subtotal = subtotal;
   }


   public int getId() {
       return id;
   }   


   public void setId(int id) {
       this.id = id;
   }   


   public int getOrderId() {
       return orderId;
   }   


   public void setOrderId(int orderId) {
       this.orderId = orderId;
   }   


   public int getEventId() {
       return eventId;
   }   


   public void setEventId(int eventId) {
       this.eventId = eventId;
   }   


   public int getQuantity() {
       return quantity;
   }   


   public void setQuantity(int quantity) {
       this.quantity = quantity;
   }   


   public double getPrice() {
       return price;
   }   


   public void setPrice(double price) {
       this.price = price;
   }   


   public double getSubtotal() {
       return subtotal;
   }   


   public void setSubtotal(double subtotal) {
       this.subtotal = subtotal;
   }
}
