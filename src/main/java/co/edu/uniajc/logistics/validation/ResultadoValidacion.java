package co.edu.uniajc.logistics.validation;

public record ResultadoValidacion(boolean aprobado, String motivo) {

    public static ResultadoValidacion exitoso() {
        return new ResultadoValidacion(true, "Pedido aprobado");
    }

    public static ResultadoValidacion rechazado(String motivo) {
        return new ResultadoValidacion(false, motivo);
    }
}
