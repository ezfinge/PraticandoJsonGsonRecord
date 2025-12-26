package Questao1;
//Crie uma classe Pessoa usando o conceito de Record em Java, com atributos como nome, idade e cidade.
// Em seguida, implemente um programa que utiliza a
// biblioteca Gson para converter um JSON representando uma pessoa em um objeto do tipo Pessoa
import Questao2.Pessoa2;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class ConversaoJsonParaObjeto1 {
    public static void main(String[] args) {
        String jsonPessoa = "{\"nome\":\"Rodrigo\",\"cidade\":\"Brasília\"}";

        Gson gson = new GsonBuilder().setLenient().create();
        Pessoa1 pessoa1 = gson.fromJson(jsonPessoa, Pessoa1.class);

        System.out.println("Objeto Pessoa: " + pessoa1);
    }
}
