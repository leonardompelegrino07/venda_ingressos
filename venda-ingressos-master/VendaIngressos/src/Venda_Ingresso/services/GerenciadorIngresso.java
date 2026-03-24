/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Venda_Ingresso.services;

import java.util.ArrayList;
import venda_ingresso.exceptions.QuantidadeInvalidaException;
import venda_ingresso.exceptions.SetorEsgotadoException;

/**
 *
 * @author Junior
 */
public class GerenciadorIngresso {
    
    private ArrayList<Ingresso> ingressos;
    private int prox = 0;        

    public GerenciadorIngresso() {
        
        ingressos = new ArrayList<>();
    }
    
    public boolean comprarIngresso(Ingresso ingresso) {
        if (quantidade <= 0) {
    throw new QuantidadeInvalidaException("Quantidade deve ser maior que zero!");
}
int quantidadeSetor = 0;

for (Ingresso i : listaIngressos) {
    if (i.getSetor().equals(setor)) {
        quantidadeSetor += i.getQuantidade();
    }
}

if (quantidadeSetor + quantidade > 10) {
    throw new SetorEsgotadoException("Setor esgotado!");
}
        
        if (ingresso != null) {
            ingresso.setCodigo(++prox);
            ingressos.add(ingresso);//Adiciona um elemento ao final do ArrayList            
            return true;
        }else{
            return false;
        }       
    }
    
    //Retorna os ingressos adquiridos
    public ArrayList<Ingresso> getIngressos() {
        return ingressos;
    }
    
}

    
    
    
    

