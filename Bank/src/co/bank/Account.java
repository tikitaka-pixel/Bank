package co.bank;

public class Account {

    private String ag;
    private String cc;
    private String name;

    private double balance;


    private static final int MAX_LENGTH = 12;

    private Log logger;

    public Account(String ag, String cc, String name) {
        this.ag = ag;
        this.cc = cc;
        setName(name);
        logger = new Log();
    }

    public void setName(String name) {
        if (name.length() > MAX_LENGTH) {
            this.name = name.substring(0, MAX_LENGTH);
        } else {
            this.name = name;
        }
    }

    public void deposit(double value){
        balance += value;
        logger.out("deposito: euros €" + balance);
    }



    public boolean withDraw(double value) {
        boolean positivo;
        if (balance < value) {
            System.out.println("Interrompido! Falta de saldo");
            return false;

        } else {
            balance -= value;
            logger.out("levantamento:"+ value +  " euros €" + balance);
            return true;
        }
    }

    public double getBalance(){
        return balance;
    }

    @Override
    public String toString() {
        String result = "A conta " + this.name + " "+ this.ag + " / " + this.cc + " possui: € " + balance;
        return result;
    }
}
