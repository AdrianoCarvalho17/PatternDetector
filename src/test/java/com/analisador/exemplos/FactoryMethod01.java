// ==========================================
// Arquivo: FactoryMethod.java
// Código para teste adaptado e retirado do material do Professor Ricardo
// ==========================================


package com.analisador.exemplos;

interface Notificacao {
    void enviar(String mensagem);
}

class EmailNotificacao implements Notificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("E-mail enviado: " + mensagem);
    }
}

class SmsNotificacao implements Notificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("SMS enviado: " + mensagem);
    }
}

interface NotificacaoFactory {
    Notificacao criarNotificacao();
}

class EmailNotificacaoFactory implements NotificacaoFactory {

    @Override
    public Notificacao criarNotificacao() {
        return new EmailNotificacao();
    }
}

class SmsNotificacaoFactory implements NotificacaoFactory {

    @Override
    public Notificacao criarNotificacao() {
        return new SmsNotificacao();
    }
}

class ServicoNotificacao {

    private NotificacaoFactory factory;

    public ServicoNotificacao(NotificacaoFactory factory) {
        this.factory = factory;
    }

    public void enviar(String mensagem) {
        Notificacao notificacao = factory.criarNotificacao();
        notificacao.enviar(mensagem);
    }
}

public class FactoryMethod01 {

    public static void main(String[] args) {

        NotificacaoFactory factory = new EmailNotificacaoFactory();

        ServicoNotificacao servico = new ServicoNotificacao(factory);

        servico.enviar("Bem-vindo!");
    }
}