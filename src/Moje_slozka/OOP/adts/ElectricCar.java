package Moje_slozka.OOP.adts;

public class ElectricCar {
    private String name;
    private int batteryCapacity, consuption, chargingSpeed, lapCount;

    private final int MAX_BATTERY_CAPACITY = batteryCapacity;

    public ElectricCar(String name, int batteryCapacity, int consuption, int chargingSpeed) {
        this.name = name;
        this.batteryCapacity = batteryCapacity;
        this.consuption = consuption;
        this.chargingSpeed = chargingSpeed;
    }

    public boolean canDrive() {
        return this.getBatteryCapacity() >= this.getConsuption();
    }

    public void drive() {
        this.setBatteryCapacity(this.getBatteryCapacity() - this.getConsuption());
    }

    public int getMAX_BATTERY_CAPACITY() {
        return MAX_BATTERY_CAPACITY;
    }

    public void Charge() {
        if (batteryCapacity >= MAX_BATTERY_CAPACITY) {

        }
    }


    @Override
    public String toString() {
        return "ElectricCar{" +
                "name='" + name + '\'' +
                ", batteryCapacity=" + batteryCapacity +
                ", consuption=" + consuption +
                ", chargingSpeed=" + chargingSpeed +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
        if (batteryCapacity > MAX_BATTERY_CAPACITY) {
            this.batteryCapacity = MAX_BATTERY_CAPACITY;
        }
    }

    public int getConsuption() {
        return consuption;
    }

    public void setConsuption(int consuption) {
        this.consuption = consuption;
    }

    public int getChargingSpeed() {
        return chargingSpeed;
    }

    public void setChargingSpeed(int chargingSpeed) {
        this.chargingSpeed = chargingSpeed;
    }
}
