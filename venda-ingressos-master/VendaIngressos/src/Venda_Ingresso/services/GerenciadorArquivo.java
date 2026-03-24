package Venda_Ingresso.services;

import venda_ingresso.entities.Ingresso;
import java.io.*;
import java.util.List;

public class GerenciadorArquivo {
    public static void serializar(List<Ingresso> ingresso, Stringg path){
        try{
            ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream(path));

            oos.writeObject(ingressos);
            oos.close();
        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());

        } finally {
            System.out.println("Serialização finalizada");
        }
    }
    }
    public static List<Ingresso> desserializar(String path) {

        List<Ingresso> ingressos = null;

        try {
            ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream(path));

            ingressos = (List<Ingresso>) ois.readObject();
            ois.close();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao carregar: " + e.getMessage());

        } finally {
            System.out.println("Desserialização finalizada");
        }

        return ingressos;
    }
    public static void exportarTxt(List<Ingresso> ingressos, String path) {

    try {
        BufferedWriter bw = new BufferedWriter(new FileWriter(path));

        for (Ingresso i : ingressos) {
            bw.write(i.toString());
            bw.newLine();
        }

        bw.close();

    } catch (IOException e) {
        System.out.println("Erro ao exportar: " + e.getMessage());

    } finally {
        System.out.println("Exportação finalizada");
    }
}


