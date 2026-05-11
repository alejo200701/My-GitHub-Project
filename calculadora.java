public abstract class calculadora {
    protected String signo;

    public abstract float operacion(float n1, float n2);

    public String getSigno() {
        return signo;
    }
}
