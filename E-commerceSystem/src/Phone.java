public class Phone extends Product{
    public Phone(String name, double price) {
        super(name, price);
    }



    @Override
    public String getDetails() {
        return "Phone " + getName();
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
