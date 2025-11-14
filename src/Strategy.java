interface IStrategy {
    public int calculate(int a, int b);
}

class Sum implements IStrategy {
    @Override
    public int calculate (int a, int b) {
        return a+b;
    }
}

class Diff implements IStrategy {
    @Override
    public int calculate (int a, int b) {
        return a-b;
    }
}

class Multiply implements IStrategy {
    @Override
    public int calculate(int a, int b) {
        return a*b;
    }
}

class Strategy {
    private IStrategy strategy;

    public void setStrategy(IStrategy strategy) {
        this.strategy = strategy;
    }

    public int getStrategy(int a, int b) {
        return strategy.calculate(a,b);
    }
}

class Main {
    public static void main (){
        Strategy operation = new Strategy();

        System.out.print("Первая стратегия Sum: ");
        operation.setStrategy(new Sum());
        System.out.println(operation.getStrategy(20,5));

        System.out.print("Вторая стратегия Diff: ");
        operation.setStrategy(new Diff());
        System.out.println(operation.getStrategy(20,5));

        System.out.print("Треться стратегия Multiply: ");
        operation.setStrategy(new Multiply());
        System.out.println(operation.getStrategy(20,5));
    }
}