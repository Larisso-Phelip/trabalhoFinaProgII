public class Endereco {
    private String rua;
    private String cep;
    private Integer numero;
    private String bairro;

    public Endereco(String rua, String cep, Integer numero, String bairro) {
        this.rua = rua;
        this.cep = cep;
        this.numero = numero;
        this.bairro = bairro;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String toString(){
        return " { " +
                "Rua: " + rua +
                " Cep: " + cep +
                " Numero: " + numero +
                " Bairro: " + bairro + " } ";
    }
}
