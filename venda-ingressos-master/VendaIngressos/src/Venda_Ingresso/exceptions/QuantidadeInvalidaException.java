package venda_ingresso.exceptions;

public class QuantidadeInvalidaException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public QuantidadeInvalidaException(String message) {
        super(message);
    }
}