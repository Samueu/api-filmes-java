package br.com.samuel.screenmatch.service;

public interface iConverteDados {

    <T> T obterDados(String json, Class<T> classe);
}
