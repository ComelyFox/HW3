interface withRadius{
    public float getRadius();
}

// Классы с совместимыми интерфейсами: КруглоеОтверстие и Шар
class RoundHole{
    private float radius;
    public RoundHole(float radius){
        this.radius = radius;
    }

    public float getRadius(){
        return radius;
    }

    public boolean fits(Ball ball){
        return this.getRadius() >= ball.getRadius();
    }
}

class Ball{
    private float radius;

    public Ball(){}
    public Ball(float radius) {
        this.radius = radius;
    }

    public float getRadius(){
        return radius;
    }
}

// Класс с несовместимым интерфейсом: Квадрат
class Square{
    private float width;
    public Square(float width) {
        this.width = width;
    }

    public float getWidth(){
        return width;
    }
}

class SquareAdapter extends Ball {
    private Square square;

    public SquareAdapter(Square square){
        this.square = square;
    }

    // Вычислим половину диагонали квадрата
    public float getRadius(){
        return (float) (square.getWidth()*Math.sqrt(2)/2);
    }
}

class Main6 {
    public static void main() {
        RoundHole hole = new RoundHole(10.3f);
        Ball ball = new Ball(9.1f);
        Square smallSquare = new Square(7.9f);
        Square bigSquare = new Square(29.6f);
        SquareAdapter smallSquareAdapter = new SquareAdapter(smallSquare);
        SquareAdapter bigSquareAdapter = new SquareAdapter(bigSquare);

        System.out.println("Проходит ли шар в отверстие? " + hole.fits(ball));
        System.out.println("Проходит ли малый квадрат в отверстие? " + hole.fits(smallSquareAdapter));
        System.out.println("Проходит ли большой квадрат в отверстие? " + hole.fits(bigSquareAdapter));
    }
}