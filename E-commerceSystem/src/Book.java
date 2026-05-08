 class Book extends Product{

     public Book(String name, double price) {
         super(name, price);
     }



     @Override
     public String getDetails() {
         return "Book " + getName();
     }

     @Override
    public String toString() {
        return "Book ";
    }
}
