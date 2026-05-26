public class LigarLampadaCommand implements Command {
        private final LampadaReceiver receptor;

    public LigarLampadaCommand(LampadaReceiver receptor) {
        this.receptor = receptor;
    }

    @Override
    public void executar() {
        receptor.ligar();
    }

    @Override
    public void desfazer() {
        receptor.desligar();
    }
}