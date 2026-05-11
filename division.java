public class division extends calculadora {
    public division() {
        this.signo = "/";
    }

    @Override
    public float operacion(float n1, float n2) {
        // La validación de división por cero se maneja en el Main para mostrar el mensaje
        return n1 / n2;
    }
}