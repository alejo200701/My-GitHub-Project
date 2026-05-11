public class multiplicacion extends calculadora {
    public multiplicacion() {
        this.signo = "*";
    }

    @Override
    public float operacion(float n1, float n2) {
        return n1 * n2;
    }
}