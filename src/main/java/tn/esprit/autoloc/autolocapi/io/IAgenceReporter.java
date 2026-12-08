package tn.esprit.autoloc.autolocapi.io;

public interface IAgenceReporter {
    void putHeader(String msg);
    void putTarif(String msg);
    void putEffectif(String msg);
    String getString();
}