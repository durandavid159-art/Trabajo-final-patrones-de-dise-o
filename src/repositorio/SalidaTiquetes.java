package repositorio;

import modelo.Registro;

public interface SalidaTiquetes {
    
    void imprimirEntrada(Registro registro);

    void imprimirSalida(Registro registro, long horas, String referencia);
}
