public class Main
{
    public static void main(String[]args){
        boolean hasHighIncome = true;
        boolean hasGoodCreditScore = true;
        boolean isEligible = hasGoodCreditScore && hasHighIncome;
        System.out.println(isEligible);
    }
}