package pemlanModul2Bab5.KonstantaFinal;

public class Vehicle {
    
    private final double load;
    private final double maxLoad = 10000;

    public Vehicle (double max, double currentLoad) {
        this.maxLoad = max;
        this.load = currentLoad;
    }

    public double getLoad() {
        return this.load;
    }
    
    public double getMaxLoad () {
        return this.maxLoad;
    }

    public boolean addBox (double weight) {
        double temp = 0.0D;
        temp = this.load + weight;

        if (temp <= maxLoad) {
            this.load = this.load + weight;
            return true;
        } else {
            return false;
        }
    }
}
