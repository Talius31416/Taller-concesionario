public class Carro {
    private String placa;
    private String modelo;
    private String color;
    private Carro(Builder builder){
        this.placa = builder.placa;
        this.modelo = builder.modelo;
        this.color = builder.color;
    }
    public static class Builder {
        private String placa;
        private String modelo;
        private String color;
        public Builder placa(String placa){
            this.placa = placa;
            return this;
        }
        public Builder modelo(String modelo){
            this.modelo = modelo;
            return this;
        }
        public Builder color(String color){
            this.color = color;
            return this;
        }

        public Carro build() {
            return new Carro(this);
        }
    }
}
