package sk.tuke.kpi.oop.game;

public class SmartCooler extends Cooler{

    private Reactor reactor;
    private boolean flag;
    public SmartCooler(Reactor reactor) {
        super(reactor);
        this.reactor = reactor;
        flag = false;
    }
    public void coolReactor() {
        if(reactor!= null) {
            if(reactor.getTemperature() >= 2500 ) {
                turnOn();
                flag = true;
            }
            if(flag){
                reactor.decreaseTemperature(1);
            }
            if(reactor.getTemperature() <= 1500 ) {
                flag = false;
                turnOff();
            }
        }
    }
}
