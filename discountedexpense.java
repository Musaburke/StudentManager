public class discountedexpense extends expense {
    double discountRate;

    public discountedexpense(String title, double amount, double discountRate) {
        super(title, amount); 
        this.discountRate = discountRate;  
    }
    
    @Override
    public double getActualAmount() {
        double original = super.getActualAmount();
        return original * (1 - discountRate/100.0);
    }

    @Override
    public String getType() {
        return "Discounted";
    }

    @Override
    public double getOriginalAmount() {
        return super.getActualAmount();
    }
}