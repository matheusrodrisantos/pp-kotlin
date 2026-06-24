class EmailNotificacao : Notificacao {
     override fun enviar(mensagem: String) {
         println("Enviando notificação por email: $mensagem")
     }
    
}