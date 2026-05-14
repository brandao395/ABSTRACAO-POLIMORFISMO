package exercicio_1;

public abstract class Pagamento {
    //Método template: define a seguencia fixa de passos
    public final void processar(double valor){
        validarPagamento(valor); //validação comum
        //passo variavel (polimorfico)
        Double taxa = calculaTaxa(valor);
        confirmarPagamento(valor + taxa); //finalização comum
    }
    //método protegido visível pela classe e subclasses 
    protected void validarPagamento (Double valor){
    if(valor <=0){
        throw new IllegalArgumentException("Valor inválido");
    }
}
protected abstract Double calculaTaxa(Double valor);

protected void confirmarPagamento(Double total){
    System.out.println("Pagamento confirmado...R$ " + total);
}
}

