package repositorio;

public interface Notificador {
    
    void enviar(String destino, String asunto, String mensaje);
}
