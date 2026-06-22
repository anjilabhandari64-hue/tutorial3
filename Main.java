abstract class Student1 {
    abstract void calculateFee();
}

class Undergraduate extends Student1 {
    @Override
    void calculateFee() {
        System.out.println("Undergraduate Fee = Rs. 60,000");
    }
}

class Graduate extends Student1 {
    @Override
    void calculateFee() {
        System.out.println("Graduate Fee = Rs. 90,000");
    }
}

public class Main {
    public static void main(String[] args) {
        Student1 s1 = new Undergraduate();
        Student1 s2 = new Graduate();

        s1.calculateFee();
        s2.calculateFee();
    }
}