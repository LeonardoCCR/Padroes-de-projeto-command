public class ControleRemotoInvoker {
    private Command comando;

        public void setComando(Command comando) {
        this.comando = comando;
    }

    public void pressionarBotao() {
        if (comando != null) {
            comando.executar();
        }
    }

    public void pressionarDesfazer() {
        if (comando != null) {
            comando.desfazer();
        }
    }
}