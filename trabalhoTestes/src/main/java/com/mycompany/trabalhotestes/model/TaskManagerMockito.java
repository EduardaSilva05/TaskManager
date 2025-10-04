/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalhotestes.model;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import repository.TarefaRepository;

/**
 *
 * @author eduar
 */
public class TaskManagerMockito {
    private final TarefaRepository repository;
    
    private List<Tarefa> tarefas = new ArrayList<>();
    private long contadorId = 1;

    public TaskManagerMockito(TarefaRepository repository){
        this.repository = repository;
    }
    
    public Tarefa adicionarTarefa(String titulo, String descricao, Prioridade prioridade) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título não pode ser vazio");
        }
        Tarefa t = new Tarefa(contadorId++, titulo, descricao, prioridade, Status.PENDENTE);
        return repository.salvar(t);
        //tarefas.add(t)
        //return t;
    }

    public void atualizarStatus(long id, Status status) {
        Tarefa t = buscarPorId(id).orElseThrow(() ->
                new IllegalArgumentException("Tarefa não encontrada"));
        t.setStatus(status);
        repository.salvar(t);
    }

    public boolean excluirTarefa(long id) {
        Optional<Tarefa> t = buscarPorId(id);
        if (t.isPresent() && t.get().getStatus() != Status.CONCLUÍDA) {
            //tarefas.remove(t.get());
            //return true;
            return repository.excluir(id);
        }
        return false;
    }

    public Optional<Tarefa> buscarPorId(long id) {
        return repository.buscarPorId(id);
        //return tarefas.stream().filter(t -> t.getId() == id).findFirst();
    }

    public List<Tarefa> getTarefas() {
        return repository.buscarTodas();
       //return tarefas;
    }
}
