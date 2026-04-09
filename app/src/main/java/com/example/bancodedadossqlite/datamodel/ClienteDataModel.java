package com.example.bancodedadossqlite.datamodel;

import android.util.Log;

import com.example.bancodedadossqlite.api.AppUtill;

public class ClienteDataModel {
    // toda classe DataModel tem essa estrutura
    // 1- atributos nome da tabela
    // 2- atributos um para um com os nomes dos campos
    // 3- Query para criar a tabela no banco de dados
    // 4- Queries de consulta
    // 5- Metodo para gerar o Script da tabela

    //1- atributos nome da tabela
    public static final String TABELA = "cliente";

    // 2- atributos um para um com os nomes dos campos
    public static final String ID = "id";

    public static final String NOME = "nome";

    public static final String EMAIL = "email";

    // 3- Query para criar a tabela no banco de dados

    public static  String QUERYCRIARTABELA = "";

    // 5- Metodo para gerar o Script da tabela
    public static String criarTabela () {
         QUERYCRIARTABELA+= "CREATE TABLE " + TABELA + "(";
         QUERYCRIARTABELA+= ID + " INTEGER PRIMARY KEY AUTOINCREMENT,";
         QUERYCRIARTABELA += NOME + " TEXT," ;
         QUERYCRIARTABELA += EMAIL + " TEXT";
         QUERYCRIARTABELA +=")";

        Log.i(AppUtill.TAG, "criartabela: " + QUERYCRIARTABELA);


         return QUERYCRIARTABELA;
    }
}
