public class Food extends MenuItem{
    private boolean isVeg;
    private String spiceLevel;

    public String getSpiceLevel(){
        return this.spiceLevel;
    }
    public boolean getIsVeg(){
        return this.isVeg;
    }

    public String getDetails() {
        return getSpiceLevel() + " " + super.getName() + (getIsVeg() ? " (Veg)" : " (Non-Veg)");
    }
}

