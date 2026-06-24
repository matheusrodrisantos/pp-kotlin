class SmsNotificacao :Notificacao{
    override fun enviar(mensagem: String) {
        println("Enviando notificação por SMS: $mensagem")
    }   
}