class SmsFactory : NotificacaoFactory() {
     override fun criarNotificacao(): Notificacao {
         return SmsNotificacao()
     }
 }