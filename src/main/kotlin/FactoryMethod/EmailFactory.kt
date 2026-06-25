class EmailFactory : NotificacaoFactory() {
     override fun criarNotificacao(): Notificacao {
         return EmailNotificacao()
     }
 }