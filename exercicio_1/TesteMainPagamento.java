package exercicio_1;

public class TesteMainPagamento {
   // método de execução de objetos da classe
   
   public static void main(String[] args) {
    Pagamento pagamento = new PagamentoCartao ();
    pagamento.processar(500.00);

   }
}
