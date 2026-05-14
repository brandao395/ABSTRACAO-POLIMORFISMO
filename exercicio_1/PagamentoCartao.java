package exercicio_1;

public class PagamentoCartao extends Pagamento{
    @Override //anotação de sobrescrita
    protected Double calculaTaxa(Double valor){
        return valor * 0.05;
    } 
}
