//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        double purchasePrice = 24.99;

        double salesTax = 0.05;

        double taxCost;

        double totalCost;

        System.out.println("The cost of your purchase is $" + purchasePrice);

        taxCost = purchasePrice * salesTax; //We haven't gone over how to round yet

        System.out.println("With a sales tax of 5%, the tax will be $" + taxCost);

        totalCost = purchasePrice + taxCost; //So I hope these decimals are acceptable

        System.out.println("The total cost of your purchase is $" + totalCost);


    }
}