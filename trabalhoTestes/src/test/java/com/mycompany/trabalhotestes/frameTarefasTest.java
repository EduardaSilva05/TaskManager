/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.trabalhotestes;

import com.mycompany.trabalhotestes.model.Prioridade;
import java.util.Arrays;
import static org.assertj.swing.data.TableCell.row;
import org.assertj.swing.edt.GuiActionRunner;
import org.assertj.swing.fixture.FrameFixture;
import org.assertj.swing.testing.AssertJSwingTestCaseTemplate;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;



/**
 *
 * @author eduar
 */
public class frameTarefasTest extends AssertJSwingTestCaseTemplate{
    private FrameFixture window;
    

    @BeforeEach
    public void setUp() {
        // Inicializa o ambiente Swing
        setUpRobot();

        // Cria e mostra o frame
        frameTarefas frame = GuiActionRunner.execute(frameTarefas::new);
        window = new FrameFixture(robot(), frame);
        window.show();
    }
    
    @AfterEach
    public void tearDown() {
        if (window != null) {
            window.cleanUp();
        }
        cleanUp();
    }

    @Test
    public void deveAdicionarTarefaComSucesso(){
        window.textBox("tfTitulo").enterText("Estudar Português");
        window.textBox("tfDescricao").enterText("Revisar Matéria");
        window.comboBox("cbPrioridade").selectItem(Prioridade.ALTO.name());
        window.button("btAddTarefa").click();
        
        window.table("tbListaTarefas").requireRowCount(1);
        window.table("tbListaTarefas").cell(row(0).column(1)).requireValue("Estudar Português");
    }
    
    @Test
    public void naoDeveAdicionarTarefaSemTitulo(){
        window.textBox("tfDescricao").enterText("Descricao");
        window.button("btAddTarefa").click();
        
        window.optionPane().requireMessage("Título é obrigatório");
    }
    
    @Test
    public void deveExcluirTarefaSelecionada(){
        window.textBox("tfTitulo").enterText("Tarefa Test");
        window.textBox("tfDescricao").enterText("Descricao");
        window.button("btAddTarefa").click();
        
        window.table("tbListaTarefas").selectRows(0);
        window.button("btExcluir").click();
        
        window.table("tbListaTarefas").requireRowCount(0);
    }
    
    @Test
    public void cbPrioridadeDeveConterTodosOsValores(){
        String[] itensCombo = window.comboBox("cbPrioridade").contents();
        
        for(Prioridade p : Prioridade.values()){
            assertTrue(Arrays.asList(itensCombo).contains(p.name()),
                    "ComboBox não contém: " + p.name());
        }
        
    }
}
