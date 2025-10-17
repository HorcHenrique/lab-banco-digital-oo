
import java.io.ObjectInputStream;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public abstract class Conta implements IConta {

	private static final int AGENCIA_PADRAO = 1;
	private static int SEQUENCIAL = 1;

	protected int agencia;
	protected int numero;
	protected double saldo;
	protected Cliente cliente;

	public Conta(Cliente cliente) {
		this.agencia = Conta.AGENCIA_PADRAO;
		this.numero = SEQUENCIAL++;
		this.cliente = cliente;
	}

	@Override
	public void sacar(double valor) {
		saldo -= valor;
	}

	@Override
	public void depositar(double valor) {
		saldo += valor;
	}

	@Override
	public void transferir(double valor, IConta contaDestino) {
		this.sacar(valor);
		contaDestino.depositar(valor);
	}

	public Consumer<Double> investir = valor -> {
		if (valor < saldo) {
			saldo -= valor;
			System.out.println(valor + "INVESTIDO");
		} else {
			System.out.println("ERRO, voce n tm tudo isso na conta");
		}

	};

	public Supplier<Boolean> MaisdMil = () -> saldo > 1000;

	public Supplier<Boolean> nomeClienteComecaComA = () -> this.cliente.getNome().startsWith("A");

	public int getAgencia() {
		return agencia;
	}

	public int getNumero() {
		return numero;
	}

	public double getSaldo() {
		return saldo;
	}

	public void JogarFora1(int valor) {
		if (valor > saldo) {

			saldo -= valor;
		}

	}

	public Consumer<Integer> jogarFora2 = n -> saldo = (saldo - n);
	public Supplier<Double>  a = () -> saldo = 0;
	public Predicate<Integer> b = n -> n == 100;





	protected void imprimirInfosComuns() {
		System.out.println(String.format("Titular: %s", this.cliente.getNome()));
		System.out.println(String.format("Agencia: %d", this.agencia));
		System.out.println(String.format("Numero: %d", this.numero));
		System.out.println(String.format("Saldo: %.2f", this.saldo));
	}
}
