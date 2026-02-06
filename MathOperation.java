package coremathlibrary;

public class MathOperation {

    private double result;

    public MathOperation() {
        this.result = 0.0;
    }

    public double getResult() {
        return result;
    }

    // [CRITICAL FIX] 
    // This MUST be 'protected' so the child classes (ArithmeticOperation) can use it.
    // If this is 'private', you will get the error in your screenshot.
    protected void setResult(double result) {
        this.result = result;
    }

    public void displayResult() {
        System.out.println("Current Result: " + result);
    }
}