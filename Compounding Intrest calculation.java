public class simple_compound_intrest {
    public static void main(String[] args) {
        int principal = 10000; 
        double rate = 8.5;
        int time = 3;
        double simple_interest = (principal * rate * time) / 100;
        System.out.println("Simple Interest: " + simple_interest);
        doube compound_interest = principal * Math.pow((1 + rate / 100), time) - principal;
        System.out.println("Compound Interest: " + compound_interest);
    }
}