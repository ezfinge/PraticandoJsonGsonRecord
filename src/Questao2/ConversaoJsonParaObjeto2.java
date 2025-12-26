package Questao2;

//Modifique o programa do Exercício anterior para permitir a
// conversão de um JSON mesmo se alguns campos estiverem ausentes ou se houver
// campos adicionais não representados no objeto Pessoa.
// Consulte a documentação da biblioteca Gson para flexibilizar a conversão.

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class ConversaoJsonParaObjeto2 {
    public static void main(String[] args) {
        String jsonPessoa = "{\"nome\":\"Rodrigo\",\"cidade\":\"Brasília\"}";

        Gson gson = new GsonBuilder().setLenient().create();
        Pessoa2 pessoa2 = gson.fromJson(jsonPessoa, Pessoa2.class);

        System.out.println("Objeto Pessoa: " + pessoa2);
    }
}
