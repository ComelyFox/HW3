import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

interface DataSource{
    public String getData();
}

// Базовый функционал
class DataManager implements DataSource{
    private String data;
    public DataManager(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }
}

// Родитель декораторов
class DataManagerDecorator implements DataSource{
    protected DataSource source;

    public DataManagerDecorator(DataSource source) {
        this.source = source;
    }

    @Override
    public String getData() {
        return source.getData();
    }
}

class FirstDecorator extends DataManagerDecorator{
    public FirstDecorator(DataSource source) {
        super(source);
    }

    @Override
    public String getData() {
        System.out.println("Данные выведены в консоль:");
        System.out.println(super.getData());
        return super.getData();
    }
}

class SecondDecorator extends DataManagerDecorator{
    public SecondDecorator(DataSource source) {
        super(source);
    }

    @Override
    public String getData() {
        try {
            Files.writeString(Paths.get("data.txt"), super.getData(), StandardOpenOption.CREATE);
            System.out.println("Данные записаны в файл \'data.txt\'");
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
        return super.getData();
    }
}
class Main5 {
    public static void main() {
        // Данные выведутся в консоль
        DataSource data1 = new FirstDecorator(new DataManager("Немного интригующей информации"));
        data1.getData();

        // Данные запишутся в файл
        DataSource data2 = new SecondDecorator(new DataManager("Немного сомнительной информации"));
        data2.getData();
    }
}