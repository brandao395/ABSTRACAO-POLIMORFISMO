package exercicio_2;

public class EmailNotificacao implements Notificacao {
    @Override //sobrescrita
    public void enviar(String mensagem){
        System.out.println("Enviando E-mail: " + mensagem);
    }
}
