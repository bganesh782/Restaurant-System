public class Drink extends MenuItem {
        private String size;
        private boolean isAlcoholic;

        public String getSize(){
            return this.size;

        }
        public boolean getIsAlcoholic(){
            return this.isAlcoholic;
        }

    public String getDetails() {
        return getSize() + " " + super.getName() + (isAlcoholic ? " (Alcoholic)" : " (Non-Alcoholic)");
    }
}
