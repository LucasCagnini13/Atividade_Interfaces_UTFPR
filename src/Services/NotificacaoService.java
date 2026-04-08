package Services;

import Interfaces.Notificacao;

public class NotificacaoService {

    private Notificacao notificacao;

    // Injeção de dependência via construtor
    public NotificacaoService(Notificacao notificacao) {
        this.notificacao = notificacao;
    }

    public void notificarUsuario(String mensagem) {
        notificacao.enviar(mensagem);
    }
}