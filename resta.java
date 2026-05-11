public class resta extends calculadora {
    public resta() {
        this.signo = "-";
    }

    @Override
    public float operacion(float n1, float n2) {
        return n1 - n2;
    }
}