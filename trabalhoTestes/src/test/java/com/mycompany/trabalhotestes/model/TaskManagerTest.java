/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.trabalhotestes.model;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author eduar
 */
public class TaskManagerTest {
    
    private TaskManager gerenciar;
    
    public TaskManagerTest() {
    }
    
    @BeforeEach
    public void setUp() {
        gerenciar = new TaskManager();
    }
    /**
     * Test of adicionarTarefa method, of class TaskManager.
     */
    
    @Test
    void CadastrarTarefaComDadosValidos(){
        Tarefa t = gerenciar.adicionarTarefa("Estudar", "Estudar Programação",
                Prioridade.BAIXO);
        
        assertNotNull(t);
        assertEquals("Estudar", t.getTitulo());
        assertEquals(Status.PENDENTE, t.getStatus());
        assertEquals(1, gerenciar.getTarefas().size());
    }
    
    @Test
    void naoDevePermitirTituloVazio(){
        Exception ex = assertThrows(IllegalArgumentException.class, 
            ()-> gerenciar.adicionarTarefa("", "Descricao", Prioridade.MÉDIO));
        
        assertEquals("Título não pode ser vazio", ex.getMessage());
    }
    
    @Test
    void deveAtualizarStatusTarefa(){
        Tarefa t = gerenciar.adicionarTarefa("Estudar", "Estudar Matemática", 
                Prioridade.BAIXO);
        gerenciar.atualizarStatus(t.getId(), Status.CONCLUÍDA);
        assertEquals(Status.CONCLUÍDA, t.getStatus());
    }
    
    @Test
    void deveExcluirTarefaExistente(){
        Tarefa t = gerenciar.adicionarTarefa("Estudar", "Estudar Português",
                Prioridade.ALTO);
        boolean excluiu = gerenciar.excluirTarefa(t.getId());
        assertTrue(excluiu);
        assertTrue(gerenciar.getTarefas().isEmpty());
    }
    
    @Test
    void naoDeveExcluirTarefaNãoExistente(){
        boolean excluiu = gerenciar.excluirTarefa(999);
        assertFalse(excluiu);
    }
    
    @Test
    void naoDeveExcluirTarefaConcluida(){
        Tarefa t = gerenciar.adicionarTarefa("Estudar", "Estudar Geografia", 
                Prioridade.BAIXO);
        gerenciar.atualizarStatus(t.getId(), Status.CONCLUÍDA);
        boolean excluiu = gerenciar.excluirTarefa(t.getId());
        assertFalse(excluiu);
        assertEquals(1, gerenciar.getTarefas().size());
    }
}
