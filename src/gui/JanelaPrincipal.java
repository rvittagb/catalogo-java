package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import model.Filme;
import model.Midia;
import model.Serie;
import service.Catalogo;
import util.Validacao;

public class JanelaPrincipal extends JFrame {

    private static final String[] GENEROS = { "Acao", "Animacao", "Comedia", "Documentario", "Drama",
            "Fantasia", "Ficcao", "Romance", "Suspense", "Terror" };

    private Catalogo catalogo;

    // registro escolhido na tabela (null quando nenhum)
    private Midia selecionado = null;

    // campos do formulario
    private JComboBox<String> cbTipo = new JComboBox<>(new String[] { "Filme", "Serie" });
    private JTextField txtTitulo = new JTextField();
    private JComboBox<String> cbGenero = new JComboBox<>(GENEROS);
    private JTextField txtAno = new JTextField();
    private JTextField txtNota = new JTextField();
    private JCheckBox chkAssistido = new JCheckBox("Ja assisti");
    private JTextField txtDuracao = new JTextField();
    private JTextField txtTemporadas = new JTextField();
    private JTextField txtEpisodios = new JTextField();

    private JTextField txtBusca = new JTextField(20);
    private JLabel lblStatus = new JLabel();
    private JLabel lblModo = new JLabel();

    private DefaultTableModel modelo;
    private JTable tabela;

    public JanelaPrincipal(Catalogo catalogo) {
        this.catalogo = catalogo;

        setTitle("Catalogo de Filmes e Series");
        setSize(950, 620);
        setMinimumSize(new Dimension(800, 520));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        painel.add(criarPainelFormulario(), BorderLayout.NORTH);
        painel.add(criarTabela(), BorderLayout.CENTER);
        painel.add(criarPainelBusca(), BorderLayout.SOUTH);
        setContentPane(painel);

        // quando troca o tipo, habilita so os campos daquele tipo
        cbTipo.addActionListener(e -> ajustarCamposDoTipo());

        limparFormulario();
        atualizarTabela(catalogo.listar());
    }

    // montagem da tela

    private JPanel criarPainelFormulario() {
        JPanel form = new JPanel(new GridLayout(0, 4, 10, 8));
        form.setBorder(BorderFactory.createTitledBorder("Dados do registro"));

        form.add(new JLabel("Tipo:"));
        form.add(cbTipo);
        form.add(new JLabel("Titulo:"));
        form.add(txtTitulo);

        form.add(new JLabel("Genero:"));
        form.add(cbGenero);
        form.add(new JLabel("Ano de lancamento:"));
        form.add(txtAno);

        form.add(new JLabel("Nota (0 a 10):"));
        form.add(txtNota);
        form.add(new JLabel("Status:"));
        form.add(chkAssistido);

        form.add(new JLabel("Duracao (min):"));
        form.add(txtDuracao);
        form.add(new JLabel("Temporadas:"));
        form.add(txtTemporadas);

        form.add(new JLabel("Episodios:"));
        form.add(txtEpisodios);
        form.add(new JLabel(""));
        form.add(new JLabel(""));

        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnAtualizar = new JButton("Atualizar");
        JButton btnRemover = new JButton("Remover");
        JButton btnLimpar = new JButton("Limpar campos");

        btnAdicionar.addActionListener(e -> adicionar());
        btnAtualizar.addActionListener(e -> atualizar());
        btnRemover.addActionListener(e -> remover());
        btnLimpar.addActionListener(e -> limparFormulario());

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        botoes.add(btnAdicionar);
        botoes.add(btnAtualizar);
        botoes.add(btnRemover);
        botoes.add(btnLimpar);
        botoes.add(lblModo);

        JPanel topo = new JPanel(new BorderLayout());
        topo.add(form, BorderLayout.CENTER);
        topo.add(botoes, BorderLayout.SOUTH);
        return topo;
    }

    private JScrollPane criarTabela() {
        String[] colunas = { "ID", "Tipo", "Titulo", "Genero", "Ano", "Nota", "Assistido", "Detalhes" };

        // tabela so para leitura, a edicao e feita pelo formulario
        modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };

        tabela = new JTable(modelo);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getTableHeader().setReorderingAllowed(false);
        tabela.setRowHeight(22);

        int[] larguras = { 40, 60, 220, 100, 60, 50, 80, 200 };
        for (int i = 0; i < larguras.length; i++) {
            tabela.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
        }

        // quando clica numa linha os dados vao para o formulario
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                carregarSelecionado();
            }
        });

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(BorderFactory.createTitledBorder("Registros (clique em uma linha para editar)"));
        return scroll;
    }

    private JPanel criarPainelBusca() {
        JButton btnBuscar = new JButton("Buscar");
        JButton btnTodos = new JButton("Mostrar todos");

        btnBuscar.addActionListener(e -> buscar());
        txtBusca.addActionListener(e -> buscar()); // enter no campo tambem busca
        btnTodos.addActionListener(e -> mostrarTodos());

        JPanel busca = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        busca.add(new JLabel("Buscar por titulo:"));
        busca.add(txtBusca);
        busca.add(btnBuscar);
        busca.add(btnTodos);

        JPanel rodape = new JPanel(new BorderLayout());
        rodape.add(busca, BorderLayout.WEST);
        rodape.add(lblStatus, BorderLayout.EAST);
        return rodape;
    }

    // acoes dos botoes

    private void adicionar() {
        try {
            Midia nova = lerFormulario(0);
            catalogo.adicionar(nova);
            JOptionPane.showMessageDialog(this, "Registro adicionado com ID " + nova.getId() + ".");
            limparFormulario();
            mostrarTodos();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Dados invalidos", JOptionPane.WARNING_MESSAGE);
        } catch (IOException e) {
            erroArquivo(e);
        }
    }

    private void atualizar() {
        if (selecionado == null) {
            JOptionPane.showMessageDialog(this, "Selecione um registro na tabela primeiro.");
            return;
        }
        try {
            Midia editada = lerFormulario(selecionado.getId());
            catalogo.atualizar(editada);
            JOptionPane.showMessageDialog(this, "Registro " + editada.getId() + " atualizado.");
            limparFormulario();
            mostrarTodos();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Dados invalidos", JOptionPane.WARNING_MESSAGE);
        } catch (IOException e) {
            erroArquivo(e);
        }
    }

    private void remover() {
        if (selecionado == null) {
            JOptionPane.showMessageDialog(this, "Selecione um registro na tabela primeiro.");
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(this,
                "Remover \"" + selecionado.getTitulo() + "\"?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            catalogo.remover(selecionado.getId());
            limparFormulario();
            mostrarTodos();
        } catch (IOException e) {
            erroArquivo(e);
        }
    }

    private void buscar() {
        String texto = txtBusca.getText().trim();
        if (texto.isEmpty()) {
            mostrarTodos();
            return;
        }
        ArrayList<Midia> resultado = catalogo.buscarPorTitulo(texto);
        atualizarTabela(resultado);
        if (resultado.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum titulo encontrado com \"" + texto + "\".");
        }
    }

    // funcoes auxiliares

    // le e valida os campos, devolve um Filme ou uma Serie
    private Midia lerFormulario(int id) {
        String titulo = Validacao.texto(txtTitulo.getText(), "Titulo");
        if (catalogo.existeTitulo(titulo, id)) {
            throw new IllegalArgumentException("Ja existe um registro com o titulo \"" + titulo + "\".");
        }
        String genero = (String) cbGenero.getSelectedItem();
        int ano = Validacao.inteiro(txtAno.getText(), "Ano", 1888, 2100);
        double nota = Validacao.decimal(txtNota.getText(), "Nota", 0, 10);
        boolean assistido = chkAssistido.isSelected();

        if (cbTipo.getSelectedItem().equals("Filme")) {
            int duracao = Validacao.inteiro(txtDuracao.getText(), "Duracao", 1, 1000);
            return new Filme(id, titulo, genero, ano, nota, assistido, duracao);
        } else {
            int temporadas = Validacao.inteiro(txtTemporadas.getText(), "Temporadas", 1, 100);
            int episodios = Validacao.inteiro(txtEpisodios.getText(), "Episodios", 1, 10000);
            if (episodios < temporadas) {
                throw new IllegalArgumentException("O numero de episodios nao pode ser menor que o de temporadas.");
            }
            return new Serie(id, titulo, genero, ano, nota, assistido, temporadas, episodios);
        }
    }

    private void carregarSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            return;
        }
        int id = (Integer) modelo.getValueAt(linha, 0);
        Midia m = catalogo.buscarPorId(id);
        if (m == null) {
            return;
        }

        selecionado = m;
        cbTipo.setSelectedItem(m.getTipo()); // tem que vir antes, porque limpa os outros campos
        txtTitulo.setText(m.getTitulo());
        selecionarGenero(m.getGenero());
        txtAno.setText(String.valueOf(m.getAno()));
        txtNota.setText(String.valueOf(m.getNota()));
        chkAssistido.setSelected(m.isAssistido());

        if (m instanceof Filme) {
            Filme f = (Filme) m;
            txtDuracao.setText(String.valueOf(f.getDuracao()));
        } else if (m instanceof Serie) {
            Serie s = (Serie) m;
            txtTemporadas.setText(String.valueOf(s.getTemporadas()));
            txtEpisodios.setText(String.valueOf(s.getEpisodios()));
        }

        lblModo.setText("Editando ID " + m.getId());
    }

    // se o genero vier do arquivo e nao estiver na lista, adiciona no dropdown
    private void selecionarGenero(String genero) {
        boolean achou = false;
        for (int i = 0; i < cbGenero.getItemCount(); i++) {
            if (cbGenero.getItemAt(i).equalsIgnoreCase(genero)) {
                cbGenero.setSelectedIndex(i);
                achou = true;
                break;
            }
        }
        if (!achou) {
            cbGenero.addItem(genero);
            cbGenero.setSelectedItem(genero);
        }
    }

    private void ajustarCamposDoTipo() {
        boolean filme = cbTipo.getSelectedItem().equals("Filme");
        txtDuracao.setEnabled(filme);
        txtTemporadas.setEnabled(!filme);
        txtEpisodios.setEnabled(!filme);

        if (filme) {
            txtTemporadas.setText("");
            txtEpisodios.setText("");
        } else {
            txtDuracao.setText("");
        }
    }

    private void limparFormulario() {
        selecionado = null;
        cbTipo.setSelectedIndex(0);
        txtTitulo.setText("");
        cbGenero.setSelectedIndex(0);
        txtAno.setText("");
        txtNota.setText("");
        chkAssistido.setSelected(false);
        txtDuracao.setText("");
        txtTemporadas.setText("");
        txtEpisodios.setText("");
        tabela.clearSelection();
        lblModo.setText("Novo registro");
        txtTitulo.requestFocus();
    }

    private void mostrarTodos() {
        txtBusca.setText("");
        atualizarTabela(catalogo.listar());
    }

    private void atualizarTabela(ArrayList<Midia> lista) {
        modelo.setRowCount(0);
        for (Midia m : lista) {
            String assistido;
            if (m.isAssistido()) {
                assistido = "Sim";
            } else {
                assistido = "Nao";
            }
            modelo.addRow(new Object[] { m.getId(), m.getTipo(), m.getTitulo(), m.getGenero(), m.getAno(),
                    m.getNota(), assistido, m.getDetalhes() });
        }
        lblStatus.setText("Mostrando " + lista.size() + " de " + catalogo.tamanho() + " registro(s)");
    }

    private void erroArquivo(IOException e) {
        JOptionPane.showMessageDialog(this, "Erro ao salvar no arquivo: " + e.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
    }
}
