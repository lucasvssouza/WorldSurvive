package com.mycompany.worldsurvive.controller;

import com.mycompany.worldsurvive.model.Denuncia;
import com.mycompany.worldsurvive.model.DenunciaDAO;
import com.mycompany.worldsurvive.model.Usuario;
import com.mycompany.worldsurvive.view.MainView;
import com.mycompany.worldsurvive.view.PieChartView;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;

public class MainController {

    private MainView view;
    private Usuario usuario;
    private String[] paises;

    public MainController(Usuario usuario, String[] paises) {
        this.usuario = usuario;
        this.paises = paises;
        this.view = new MainView(usuario.getUsername(), paises);

        view.btnAdd.addActionListener(e -> adicionarDenuncia());

        view.btnListar.addActionListener(e -> listarDenuncias());

        view.btnGrafico.addActionListener(e -> gerarGrafico());

        view.btnLogout.addActionListener(e -> {
            view.dispose(); 
            new AuthController();
        });

        view.setVisible(true);
        listarDenuncias(); 
    }

    private void adicionarDenuncia() {
        String tipo = (String) view.cbTipo.getSelectedItem();
        int gravidade = (int) view.cbGravidade.getSelectedItem();

        Denuncia d = new Denuncia(usuario.getId(), usuario.getPais(), tipo, gravidade);
        boolean ok = DenunciaDAO.inserir(d);

        if (ok) {
            JOptionPane.showMessageDialog(view, "Denúncia registrada com sucesso!");
            listarDenuncias(); 
        } else {
            JOptionPane.showMessageDialog(view, "Falha ao registrar denúncia.");
        }
    }

    private void listarDenuncias() {
        List<Denuncia> denuncias = DenunciaDAO.listarTodos();
        StringBuilder sb = new StringBuilder("ID | Região | Tipo | Gravidade\n");
        sb.append("--------------------------------------------------\n");
        for (Denuncia d : denuncias) {
            sb.append(String.format("%d | %s | %s | %d\n", d.getId(), d.getRegiao(), d.getTipo(), d.getGravidade()));
        }
        view.taListagem.setText(sb.toString());
    }

    private void gerarGrafico() {
        String paisSelecionado = (String) view.cbRegiao.getSelectedItem();
        if (paisSelecionado == null) {
            JOptionPane.showMessageDialog(view, "Selecione um país para gerar o gráfico.");
            return;
        }

        Map<String, Integer> dados = DenunciaDAO.contarPorPais(paisSelecionado);

        if (dados.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Não há dados para a região selecionada.");
        } else {
            PieChartView chart = new PieChartView("Denúncias por Tipo em " + paisSelecionado, dados);
            chart.setVisible(true);
        }
    }
}
