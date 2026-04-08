import Interfaces.Notificacao;
import Models.NotificacaoEmail;
import Models.NotificacaoSMS;
import Services.NotificacaoService;

public class Main {
    public static void main(String[] args) {

        // Criando objeto de notificação recebendo implementação de NotificaçãoEmail
        Notificacao notificacao = new NotificacaoEmail();
        NotificacaoService service = new NotificacaoService(notificacao);

        service.notificarUsuario("Seu pedido foi aprovado!");

        // Troca de implementação
        notificacao = new NotificacaoSMS();
        service = new NotificacaoService(notificacao);

        service.notificarUsuario("Seu código é 1234");
    }
}