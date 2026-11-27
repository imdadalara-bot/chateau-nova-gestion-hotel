public abstract class OptionDecorator implements StrategieTarif {
    protected StrategieTarif wrapped; // la stratégie enveloppée

    public OptionDecorator(StrategieTarif wrapped) {
        this.wrapped = wrapped;
    }
}