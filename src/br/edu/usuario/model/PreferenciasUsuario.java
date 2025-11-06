package br.edu.usuario.model;
import javax.swing.*;
import java.awt.*;

public class PreferenciasUsuario extends JFrame {
    
    private JLabel lblTema, lblNotificacoes, lblVolume;
    private JComboBox<String> comboTema;
    private JCheckBox checkNotificacoes;
    private JSlider sliderVolume;
    private JButton btnSalvar;
    private JTextArea textAreaResultado;
    
    
    private Usuario usuario;
    
    
    public PreferenciasUsuario() {
       
        usuario = new Usuario();
        
     
        setTitle("Configuração de Preferências");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        
       
        inicializarComponentes();
        
        
        configurarAcoes();
        
        
        aplicarTema();
        
      
        setVisible(true);
    }
    
    private void inicializarComponentes() {
       
        lblTema = new JLabel("Tema:");
        lblTema.setBounds(30, 30, 100, 25);
        add(lblTema);
        
        String[] temas = {"Claro", "Escuro"};
        comboTema = new JComboBox<>(temas);
        comboTema.setBounds(150, 30, 150, 25);
        add(comboTema);
        
       
        lblNotificacoes = new JLabel("Notificações:");
        lblNotificacoes.setBounds(30, 80, 100, 25);
        add(lblNotificacoes);
        
        checkNotificacoes = new JCheckBox("Habilitar notificações");
        checkNotificacoes.setBounds(150, 80, 200, 25);
        checkNotificacoes.setSelected(true);
        add(checkNotificacoes);
        
      
        lblVolume = new JLabel("Volume:");
        lblVolume.setBounds(30, 130, 100, 25);
        add(lblVolume);
        
        sliderVolume = new JSlider(0, 100, 50);
        sliderVolume.setBounds(150, 130, 300, 50);
        sliderVolume.setMajorTickSpacing(25);
        sliderVolume.setMinorTickSpacing(5);
        sliderVolume.setPaintTicks(true);
        sliderVolume.setPaintLabels(true);
        add(sliderVolume);
        
       
        btnSalvar = new JButton("Salvar Preferências");
        btnSalvar.setBounds(150, 200, 180, 35);
        add(btnSalvar);
        
        
        textAreaResultado = new JTextArea();
        textAreaResultado.setBounds(30, 260, 430, 180);
        textAreaResultado.setEditable(false);
        textAreaResultado.setFont(new Font("Arial", Font.PLAIN, 14));
        textAreaResultado.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        add(textAreaResultado);
    }
    
    private void configurarAcoes() {
    	 btnSalvar.addActionListener(e -> salvarPreferencias());
         
       
         comboTema.addActionListener(e -> aplicarTema());
     }
     
     private void salvarPreferencias() {
     
         String tema = (String) comboTema.getSelectedItem();
         boolean notificacoes = checkNotificacoes.isSelected();
         int volume = sliderVolume.getValue();
         
      
         usuario.setTema(tema);
         usuario.setNotificacoesHabilitadas(notificacoes);
         usuario.setVolume(volume);
         
         
         textAreaResultado.setText(usuario.toString());
         
         
         JOptionPane.showMessageDialog(this,
             "Preferências salvas com sucesso!",
             "Sucesso",
             JOptionPane.INFORMATION_MESSAGE);
     }
     
     private void aplicarTema() {
         String temaSelecionado = (String) comboTema.getSelectedItem();
         
         if (temaSelecionado.equals("Escuro")) {
            
             getContentPane().setBackground(new Color(45, 45, 45));
             lblTema.setForeground(Color.WHITE);
             lblNotificacoes.setForeground(Color.WHITE);
             lblVolume.setForeground(Color.WHITE);
             checkNotificacoes.setBackground(new Color(45, 45, 45));
             checkNotificacoes.setForeground(Color.WHITE);
             sliderVolume.setBackground(new Color(45, 45, 45));
             sliderVolume.setForeground(Color.WHITE);
             textAreaResultado.setBackground(new Color(60, 60, 60));
             textAreaResultado.setForeground(Color.WHITE);
         } else {
            
             getContentPane().setBackground(Color.WHITE);
             lblTema.setForeground(Color.BLACK);
             lblNotificacoes.setForeground(Color.BLACK);
             lblVolume.setForeground(Color.BLACK);
             checkNotificacoes.setBackground(Color.WHITE);
             checkNotificacoes.setForeground(Color.BLACK);
             sliderVolume.setBackground(Color.WHITE);
             sliderVolume.setForeground(Color.BLACK);
             textAreaResultado.setBackground(Color.WHITE);
             textAreaResultado.setForeground(Color.BLACK);
         }
         
         
         repaint();
     }
     
    
     public Usuario getUsuario() {
         return usuario;
         }
     }