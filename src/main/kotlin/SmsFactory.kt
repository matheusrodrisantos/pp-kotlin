class SmsFactory : NotificacaoFactory() {
     override fun criarNotificacao(tipo: String): Notificacao {
         return SmsNotificacao()
     }
 }