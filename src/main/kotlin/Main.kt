fun main() {
    
    val notiticacaoEmail: Notificacao = EmailFactory().criarNotificacao()
    notiticacaoEmail.enviar("Vamos que vamos Brasil")
    
    val notiticacaoSms: Notificacao = SmsFactory().criarNotificacao()
    notiticacaoSms.enviar("Vamos que vamos Vinimalvadezaa")
    
    
    val notiticacaoTelegram: Notificacao = TelegramFactory().criarNotificacao()
    notiticacaoTelegram.enviar("Vamos que vamos Telegram")
}
