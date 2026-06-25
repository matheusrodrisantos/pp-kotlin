class TelegramFactory : NotificacaoFactory() {
     override fun criarNotificacao(): Notificacao {
         return TelegramNotificacao()
     }
    
}