public class suma extends calculadora {
    public suma() {
        this.signo = "+";
    }

    @Override
    public float operacion(float n1, float n2) {
        return n1 + n2;
    }
}