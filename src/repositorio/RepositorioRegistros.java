package repositorio;

import java.util.List;

import modelo.Registro;

public interface RepositorioRegistros {
    
    void guardar(Registro registro);

    Registro buscarActivo(String identificador);

    int contarActivosPorTipo(String tipo);

    int contarPorTipo(String tipo);

    List<Registro> listar();

}
