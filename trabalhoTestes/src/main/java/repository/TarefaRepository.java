/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository;

import com.mycompany.trabalhotestes.model.Tarefa;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author eduar
 */
public interface TarefaRepository {
    Tarefa salvar(Tarefa tarefa);
    Optional<Tarefa> buscarPorId(Long id);
    boolean excluir(long id);
    List<Tarefa> buscarTodas();
}
