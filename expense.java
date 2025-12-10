public class expense {
    String title;
    double amount;

    public expense(String title, double amount) {
        this.title = title;
        this.amount = amount;
    }
    public String getTitle() {
        return title;
    }
    public double getActualAmount() {
        return amount;
    }
    public String getType() {
        return "Standard";
    }
    public double getOriginalAmount() {
        return amount;
    }
}
