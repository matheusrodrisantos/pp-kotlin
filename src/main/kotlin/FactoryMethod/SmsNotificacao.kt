class SmsNotificacao :Notificacao{
    
    init {
        
        val a = 100;
        val b = 2000000;
        val c = a + b;
        
        println("SmsNotificacao criado $c")
    }
    override fun enviar(mensagem: String) {
        println("Enviando notificação por SMS: $mensagem")
    }   
}