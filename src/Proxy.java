interface Subject {
    void display();
}
class RealSubject implements Subject {
    private String name;
    public RealSubject(String name){
        this.name = name;
    }
    @Override
    public void display(){
        System.out.println("Реальный обработчик: " + name);
    }
}
class Proxy implements Subject {
    private RealSubject realSubject;
    private String name;
    public Proxy(String name){
        this.name = name;
    }
    @Override
    public void display(){
        if (realSubject == null){
            realSubject = new RealSubject(name);
        }
        System.out.println("Работает заместитель");
        realSubject.display();
        System.out.println("Заместитель отработал успешно");
    }
}
class Main4{
    public static void main(){
        Proxy proxy = new Proxy("Важное сообщение");
        proxy.display();
    }
}