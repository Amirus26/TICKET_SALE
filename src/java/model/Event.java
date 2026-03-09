package model;


import java.sql.Timestamp;




public class Event {
   private int id;
   private int categoryId;
   private String categoryName;
   private String title;
   private String description;
   private String location;
   private Timestamp eventDate;
   private double price;
   private int availableTickets;
   private String imageUrl;


   public Event() {
   }


   public Event(int id, int categoryId, String categoryName, String title, String description, String location, Timestamp eventDate, double price, int availableTickets, String imageUrl) {
       this.id = id;
       this.categoryId = categoryId;
       this.categoryName = categoryName;
       this.title = title;
       this.description = description;
       this.location = location;
       this.eventDate = eventDate;
       this.price = price;
       this.availableTickets = availableTickets;
       this.imageUrl = imageUrl;
   }


   public Event(int categoryId, String title, String description, String location, Timestamp eventDate, double price, int availableTickets, String imageUrl) {
       this.categoryId = categoryId;
       this.title = title;
       this.description = description;
       this.location = location;
       this.eventDate = eventDate;
       this.price = price;
       this.availableTickets = availableTickets;
       this.imageUrl = imageUrl;
   }


   public int getId() {
       return id;
   }   


   public void setId(int id) {
       this.id = id;
   }   


   public int getCategoryId() {
       return categoryId;
   }   


   public void setCategoryId(int categoryId) {
       this.categoryId = categoryId;
   }   


   public String getCategoryName() {
       return categoryName;
   }   


   public void setCategoryName(String categoryName) {
       this.categoryName = categoryName;
   }   


   public String getTitle() {
       return title;
   }   


   public void setTitle(String title) {
       this.title = title;
   }   


   public String getDescription() {
       return description;
   }   


   public void setDescription(String description) {
       this.description = description;
   }   


   public String getLocation() {
       return location;
   }   


   public void setLocation(String location) {
       this.location = location;
   }   


   public Timestamp getEventDate() {
       return eventDate;
   }   


   public void setEventDate(Timestamp eventDate) {
       this.eventDate = eventDate;
   }   


   public double getPrice() {
       return price;
   }   


   public void setPrice(double price) {
       this.price = price;
   }   


   public int getAvailableTickets() {
       return availableTickets;
   }   


   public void setAvailableTickets(int availableTickets) {
       this.availableTickets = availableTickets;
   }   


   public String getImageUrl() {
       return imageUrl;
   }   


   public void setImageUrl(String imageUrl) {
       this.imageUrl = imageUrl;
   }
}
