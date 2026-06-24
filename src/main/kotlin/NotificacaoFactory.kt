abstract class NotificacaoFactory {
    abstract fun criarNotificacao(tipo: String): Notificacao

    fun enviarNotificacao(mensagem: String) {
        val notificador: Notificacao = criarNotificacao("email")
        
    }
}

