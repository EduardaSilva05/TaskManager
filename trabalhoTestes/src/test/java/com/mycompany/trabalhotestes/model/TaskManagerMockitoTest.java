/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.trabalhotestes.model;

import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.Mockito;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import repository.TarefaRepository;

/**
 *
 * @author eduar
 */
public class TaskManagerMockitoTest {
    
    private TarefaRepository repository;
    private TaskManagerMockito gerenciar;
    
    @BeforeEach
    public void setUp() {
        repository = Mockito.mock(TarefaRepository.class);
        gerenciar = new TaskManagerMockito(repository);
    }
    
    @Test
    void deveSalvarTarefa(){
        Tarefa t = new Tarefa(1, "Estudar", "Estudar aula", Prioridade.ALTO,
        Status.PENDENTE);
        when(repository.salvar(any(Tarefa.class))).thenReturn(t);
        
        Tarefa resultado = gerenciar.adicionarTarefa("Estudar", 
                "Estudar Inglês", Prioridade.BAIXO);
        
        assertEquals("Estudar", resultado.getTitulo());
        verify(repository, times(1)).salvar(any(Tarefa.class));
    }
    
    @Test
    void deveBuscarTarefaPorId(){
        Tarefa t = new Tarefa(1, "Estudar", "Estudar Java", Prioridade.BAIXO,
        Status.PENDENTE);
        when(repository.buscarPorId(1L)).thenReturn(Optional.of(t));
        
        Optional<Tarefa> resultado = gerenciar.buscarPorId(1L);
        
        assertTrue(resultado.isPresent());
        assertEquals("Estudar", resultado.get().getTitulo());
        verify(repository, times(1)).buscarPorId(1L);
    }
    
    @Test
    void deveExcluirTarefa(){
        Tarefa t = new Tarefa(1, "Estudar", "Estudar Angular", Prioridade.BAIXO,
        Status.PENDENTE);
        when(repository.buscarPorId(1L)).thenReturn(Optional.of(t));
        when(repository.excluir(1L)).thenReturn(true);
        
        boolean excluiu = gerenciar.excluirTarefa(1L);
        
        assertTrue(excluiu);
        verify(repository, times(1)).buscarPorId(1L);
        verify(repository, times(1)).excluir(1L);
    }
    
    @Test
    void deveTratarExcecaoAoBuscar(){
        when(repository.buscarPorId(1L)).thenThrow(new RuntimeException("Erro"));
        
        Exception ex = assertThrows(RuntimeException.class, () -> 
        gerenciar.buscarPorId(1L));
        
        assertEquals("Erro", ex.getMessage());
        verify(repository, times(1)).buscarPorId(1L);
    }
    
    
}
