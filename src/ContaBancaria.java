public class ContaBancaria {
    private String titular;
    private double saldo;
    private boolean isActive = false;

    public void setSaldo(double saldo) { this.saldo = saldo; }
    public void setTitular(String titular) { this.titular = titular; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }

    public boolean getIsActive() { return isActive; }
    public void setIsActive(boolean active) { isActive = active; }

    public void exibirSaldo(){
        System.out.println("💰 Seu saldo é: R$ " + saldo);
    }

    public void depositar(Double valor){
        saldo += valor;
        System.out.println("💸 Foi depositado R$ " + valor);
        System.out.println("=================================");
        exibirSaldo();
    }



    public void sacar(Double valor){
        saldo -= valor;
        System.out.println("💵 Você sacou R$ " + valor);
        System.out.println("=================================");
        exibirSaldo();
    }

}
