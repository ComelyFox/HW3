abstract class Component{
    protected int level;
    protected String textHelp;

    protected Component component;

    public void setNext (Component component) {
        this.component = component;
    }

    public void showHelp(int level){
        if (this.level == level) {
            System.out.println(textHelp);
        }
        else {
            component.showHelp(level);
        }
    }
}

class FirstComponent extends Component{
    protected int level = 1;
    protected String textHelp = "Это обработчик 1-го уровня";

    public  FirstComponent() {};

    public void showHelp(int level){
        if (this.level == level) {
            System.out.println("Подсказка: " + textHelp);
        }
        else {
            super.showHelp(level);
        }
    }
}

class SecondComponent extends Component {
    protected int level = 2;
    protected String textHelp = "Это обработчик 2-го уровня";

    public SecondComponent() {
    }

    public void showHelp(int level) {
        if (this.level == level) {
            System.out.println("Подсказка: " + textHelp);
        } else {
            super.showHelp(level);
        }
    }
}

class Main2 {
    public static void main() {
        FirstComponent first = new FirstComponent();
        SecondComponent second = new SecondComponent();
        first.setNext(second);

        first.showHelp(1);
        first.showHelp(2);
    }
}