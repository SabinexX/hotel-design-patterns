package br.com.hotel.decorator;

public class LavanderiaDecorator extends HospedagemDecorator {

    private static final double VALOR_DA_LAVACAO_POR_DIARIA = 20.00;

    private final long quantidadeDiarias;

    public LavanderiaDecorator(
            Hospedagem hospedagem,
            long quantidadeDiarias) {

        super(hospedagem);

        if (quantidadeDiarias <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade de diárias deve ser positiva.");
        }

        this.quantidadeDiarias = quantidadeDiarias;
    }

    @Override
    public double calcularCusto() {
        return super.calcularCusto() + (VALOR_DA_LAVACAO_POR_DIARIA * quantidadeDiarias);
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + " + Lavanderia";
    }
}