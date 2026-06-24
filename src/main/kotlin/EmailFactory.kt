class EmailFactory : NotificacaoFactory() {
     override fun criarNotificacao(tipo: String): Notificacao {
         return EmailNotificacao()
     }
 }