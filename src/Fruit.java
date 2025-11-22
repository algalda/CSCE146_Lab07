//Robert Albetel
public class Fruit implements Comparable<Fruit> {
    private String type;
    private double weight;
    public Fruit() {
        type = "Apple";
        weight = 1.0;
    }
    public Fruit(String type, double weight) {
        if (type.equalsIgnoreCase("apple") || type.equalsIgnoreCase("banana") || type.equalsIgnoreCase("orange")) {
            this.type = type;
        } else {
            this.type = "Apple";
        }
        this.weight = weight;
    }
    public String getType() {
        return type;
    }
    public double getWeight() {
        return weight;
    }
    public void setType(String type) {
        if (type.equalsIgnoreCase("apple") || type.equalsIgnoreCase("banana") || type.equalsIgnoreCase("orange")) {
            this.type = type;
        }
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }
    @Override
    public String toString() {
        return "Type: " + type + ", Weight: " + weight;
    }
    @Override
    public int compareTo(Fruit other) {
        if (this.weight < other.weight) {
            return -1;
        } else if (this.weight > other.weight) {
            return 1;
        } else {
            return 0;
        }
    }
}