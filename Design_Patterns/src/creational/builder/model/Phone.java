package creational.builder.model;

public class Phone {
    private final String os;
    private final int ram;
    private final String processor;
    private final double screenSize;
    private final int battery;

    private Phone(PhoneBuilder phoneBuilder) {
        this.os = phoneBuilder.os;
        this.ram = phoneBuilder.ram;
        this.processor = phoneBuilder.processor;
        this.screenSize = phoneBuilder.screenSize;
        this.battery = phoneBuilder.battery;
    }

    //1. Why we use inner class?
    //To access private constructor of base class
    //2. Why do we use static inner clas?
    //To not wait for object of outer class to be created, directly create Builder object
    public static class PhoneBuilder{
        private String os;
        private int ram;
        private String processor;
        private double screenSize;
        private int battery;

        //Constructor to have mandatory fields, rest are optional
        public PhoneBuilder(String os){
            this.os=os;
        }


        public PhoneBuilder setOs(String os) {
            this.os = os;
            return this;
        }

        public PhoneBuilder setRam(int ram) {
            this.ram = ram;
            return this;
        }

        public PhoneBuilder setProcessor(String processor) {
            this.processor = processor;
            return this;
        }

        public PhoneBuilder setScreenSize(double screenSize) {
            this.screenSize = screenSize;
            return this;
        }

        public PhoneBuilder setBattery(int battery) {
            this.battery = battery;
            return this;
        }

        //copies all the data member values to builder and return a base class object
        public Phone getPhone(){
            return new Phone(this);
        }
    }

    @Override
    public String toString() {
        return "Phone{" +
                "os='" + os + '\'' +
                ", ram=" + ram +
                ", processor='" + processor + '\'' +
                ", screenSize=" + screenSize +
                ", battery=" + battery +
                '}';
    }
}
