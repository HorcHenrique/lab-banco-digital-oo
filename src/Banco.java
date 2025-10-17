import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Banco {

	private String nome;
	private List<Conta> contas = new ArrayList<>();

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<Conta> getContas() {
		return contas;
	}

	public void setContas(List<Conta> contas) {
		this.contas = contas;
	}

	// tamanho de contas com mais de 50 reais
	public Predicate<Conta> maisd50 = conta -> conta.getSaldo() > 50;
	public Supplier<Integer> ContasMais50 =  () -> (int)contas.stream().filter(maisd50).count();


	public Supplier<Integer> contaamais0 = () -> (int)contas.stream().filter(maisd50).count();



}
