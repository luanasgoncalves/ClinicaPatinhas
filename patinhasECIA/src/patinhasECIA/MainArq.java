package patinhasECIA;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.time.LocalDate;

public class MainArq {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Path caminho = Path.of("arquivos", "animais.csv");
		try {
		    List<String> linhas = Files.readAllLines(caminho);
		    for (int i = 1; i < linhas.size(); i++) {
		        String[] partes = linhas.get(i).split(";");
		        Animal Bob = new Cachorro(partes[0], LocalDate.parse(partes[i]), partes[2], partes[3], true, partes[6], partes[7], partes[8], Double.parseDouble(partes[9]));
		        System.out.println(Bob.getNome() + Bob.getTutor() + Bob.getObservacao());
		        //Nome	Data de Nascimento 	Tutor	Obs	cadastro	porte	raça	cor	peso

		        //alunos.add(new Aluno(id, partes[1], partes[2]));
		    }
		} catch (Exception e) {
		    System.out.println("Erro ao ler: " + e.getMessage());
		}
	}

}
