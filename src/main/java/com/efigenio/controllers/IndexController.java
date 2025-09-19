package com.efigenio.controllers;

import io.javalin.http.Handler;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedWriter;

public class IndexController {

    private String caminhoArquivo = "arquivo.txt";
    
    public Handler get = ctx -> {
        ctx.render("index.ftl");
        gravarArquivo();
        lerArquivoDeTexto();
    };

    public void lerArquivoDeTexto() {

        try {
            BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo));
            String linha;
            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }
            br.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void gravarArquivo(){
        String conteudo = "Guilherme";

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoArquivo, true));
            bw.write(conteudo);
            bw.newLine();
            bw.close();
            
        } catch (Exception e) {
            System.out.println("deu erro seu bosta");
        }
    }

}
