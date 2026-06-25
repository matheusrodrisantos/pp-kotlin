class TelegramNotificacao : Notificacao {
    override fun enviar(mensagem: String) {
        println("Enviando notificação por Telegram: $mensagem")
    }
}