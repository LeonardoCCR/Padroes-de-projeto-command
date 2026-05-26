public class DesligarLampadaCommand implements Command {
    private final LampadaReceiver receptor;

        public DesligarLampadaCommand(LampadaReceiver receptor) {
        this.receptor = receptor;
    }

    @Override
    public void executar() {
        receptor.desligar();
    }

    @Override
        public void desfazer() {
        receptor.ligar();
    }
}