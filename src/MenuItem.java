public abstract class MenuItem {
    private int id;
    private String name;
    private double price;
    private Food food;

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return this.price;
    }
    public String grtDetails(){
        return "ID: " + getId() + " " + food.getDetails() + " " + getPrice();
    }
}
