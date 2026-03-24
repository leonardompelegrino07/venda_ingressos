package venda_ingresso.enums;

public enum SetorEnum {

    AMARELO(100),
    AZUL(150),
    BRANCO(200),
    VERDE(250);

    private double valor;

    SetorEnum(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }
}