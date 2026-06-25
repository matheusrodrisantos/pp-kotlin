class EmailNotificacao : Notificacao {
    init {
        val a = 100;
        val b = 200;
        val c = a + b;
        println("EmailNotificacao criado $c")
        
        
    }
     override fun enviar(mensagem: String) {
         println("Enviando notificação por email: $mensagem")
     }
    
}