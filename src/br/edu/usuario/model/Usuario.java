package br.edu.usuario.model;

public class Usuario {
	 private String tema;
	    private boolean notificacoesHabilitadas;
	    private int volume;
	    
	    
	    public Usuario() {
	       
	        this.tema = "Claro";
	        this.notificacoesHabilitadas = true;
	        this.volume = 50;
	    }
	    
	   
	    public Usuario(String tema, boolean notificacoesHabilitadas, int volume) {
	        this.tema = tema;
	        this.notificacoesHabilitadas = notificacoesHabilitadas;
	        this.volume = volume;
	    }
	    
	   
	    public String getTema() {
	        return tema;
	    }
	    
	    public boolean isNotificacoesHabilitadas() {
	        return notificacoesHabilitadas;
	    }
	    
	    public int getVolume() {
	        return volume;
	    }
	    
	    
	    public void setTema(String tema) {
	        this.tema = tema;
	    }
	    
	    public void setNotificacoesHabilitadas(boolean notificacoesHabilitadas) {
	        this.notificacoesHabilitadas = notificacoesHabilitadas;
	    }
	    
	    public void setVolume(int volume) {
	        this.volume = volume;
	    }
	    
	    
	    @Override
	    public String toString() {
	        String notif = notificacoesHabilitadas ? "Habilitadas" : "Desabilitadas";
	        return "=== PREFERÊNCIAS DO USUÁRIO ===\n\n" +
	               "Tema: " + tema + "\n" +
	               "Notificações: " + notif + "\n" +
	               "Volume: " + volume + "%";
}
}
