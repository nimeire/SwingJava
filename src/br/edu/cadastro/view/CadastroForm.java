package br.edu.cadastro.view;
import br.edu.cadastro.model.Cliente;
import javax.swing.*;
import java.awt.*;

public class CadastroForm extends JFrame {
    private static final long serialVersionUID = 1L;
    
    private JLabel lblNome, lblIdade, lblSexo, lblResultado;
    private JTextField txtNome;
    private JSpinner spinnerIdade;
    private JRadioButton rbMasculino, rbFeminino;
    private ButtonGroup groupSexo;
    private JButton btnEnviar;


    public CadastroForm() {

        setTitle("Sistema de Cadastro de Cliente");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);


        inicializarComponentes();


        configurarAcoes();


        setVisible(true);
    }

    private void inicializarComponentes() {

        lblNome = new JLabel("Nome:");
        lblNome.setBounds(30, 30, 100, 25);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(150, 30, 250, 25);
        add(txtNome);


        lblIdade = new JLabel("Idade:");
        lblIdade.setBounds(30, 70, 100, 25);
        add(lblIdade);

        SpinnerNumberModel modeloIdade = new SpinnerNumberModel(18, 0, 120, 1);
        spinnerIdade = new JSpinner(modeloIdade);
        spinnerIdade.setBounds(150, 70, 100, 25);
        add(spinnerIdade);


        lblSexo = new JLabel("Sexo:");
        lblSexo.setBounds(30, 110, 100, 25);
        add(lblSexo);

        rbMasculino = new JRadioButton("Masculino");
        rbMasculino.setBounds(150, 110, 100, 25);
        add(rbMasculino);

        rbFeminino = new JRadioButton("Feminino");
        rbFeminino.setBounds(260, 110, 100, 25);
        add(rbFeminino);


        groupSexo = new ButtonGroup();
        groupSexo.add(rbMasculino);
        groupSexo.add(rbFeminino);


        btnEnviar = new JButton("Enviar");
        btnEnviar.setBounds(150, 160, 100, 30);
        add(btnEnviar);


        lblResultado = new JLabel("");
        lblResultado.setBounds(30, 220, 380, 80);
        lblResultado.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        lblResultado.setHorizontalAlignment(SwingConstants.CENTER);
        lblResultado.setVerticalAlignment(SwingConstants.CENTER);
        add(lblResultado);
    }

    private void configurarAcoes() {
        btnEnviar.addActionListener(e -> enviarFormulario());
    }

    private void enviarFormulario() {

        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Por favor, preencha o campo Nome!",
                "Erro de Validação",
                JOptionPane.ERROR_MESSAGE);
            return;
        }


        if (!rbMasculino.isSelected() && !rbFeminino.isSelected()) {
            JOptionPane.showMessageDialog(this,
                "Por favor, selecione o Sexo!",
                "Erro de Validação",
                JOptionPane.ERROR_MESSAGE);
            return;
        }


        String nome = txtNome.getText();
        int idade = (int) spinnerIdade.getValue();
        String sexo = rbMasculino.isSelected() ? "Masculino" : "Feminino";


        Cliente cliente = new Cliente(nome, idade, sexo);


        lblResultado.setText("<html><center><b>Dados Cadastrados:</b><br>" +
                           cliente.toString() + "</center></html>");


        JOptionPane.showMessageDialog(this,
            "Cadastro realizado com sucesso!",
            "Sucesso",
            JOptionPane.INFORMATION_MESSAGE);
    }
}