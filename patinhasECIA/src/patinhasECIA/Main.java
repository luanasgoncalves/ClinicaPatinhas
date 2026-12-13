package patinhasECIA;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

	public static void main(String[] args) {
		
		Path caminho = Path.of("arquivos", "listaAnimais");
		try {
			Files.writeString(caminho, "bob");
		}catch(Exception e){
			
		}
		ArrayList <Animal> listaAnimais = new ArrayList<Animal> ();
		//Cachorro Bob = new Cachorro("Bob", LocalDate.parse("2018-05-05"), "Loni", "gordo", true, 'p', "salsicha", "caramelo", 120);
		Gato Joca = new Gato("Joca", LocalDate.parse("2020-05-03"), "Iara", "gigante", true, "Ragdoll", "branco e cinza", 'm', 500);
		listaAnimais.add(Bob);
		listaAnimais.add(Joca);
		String Nome;
		
		Scanner entrada = new Scanner(System.in);
		GeraMenu.DesenharMenuPrincipal();
		int input = entrada.nextInt();
		
		switch(input) {
		case 1:
			for(int i = 0; i<listaAnimais.size();i++) {
				Animal auxiliar = listaAnimais.get(i);
				System.out.println(auxiliar.getNome());
			}
			//consulta lista de animais registrados 
			break;
		case 2:
			System.out.println("Informe o nome do animal ao qual a consulta deve ser agendada");
			Nome = entrada.nextLine();
			for(int i = 0; i<listaAnimais.size();i++) {
				Animal auxiliar = listaAnimais.get(i);
				if (Nome == auxiliar.getNome()) {
					System.out.println("Isira a Data para o qual deseja marcar a consulta");
					LocalDateTime agenda = LocalDateTime.parse(entrada.nextLine());
					System.out.println("Isira o nome Veterinario");
					String nomeVet = entrada.nextLine();
					//teste aqui
					
					Consulta consAux = new Consulta(Nome, agenda, nomeVet);
					auxiliar.adicionarConsulta(consAux);
					listaAnimais.set(i, auxiliar);
					System.out.println("Consulta agendada com sucesso");
					break;
				}
			}
			//agendar consulta
			break;
		case 3:
			System.out.println("Informe o nome do animal ao qual a consulta deve ser agendada");
			Nome = entrada.nextLine();
			System.out.println("diigte a data da consulta a ser remarcada");
			LocalDateTime antiga = LocalDateTime.parse(entrada.nextLine());
			//procura a consulta
			//percorre o animal ate achar a consulta em questão
			// aux = animal.get(i)
			System.out.println("diigte a nova data da consulta");
			LocalDateTime nova = LocalDateTime.parse(entrada.nextLine());
			//aux.setData(nova);
			//animal.set(i. aux);
			
			//remarcar consulta
			break;
		case 4:
			//registrar novo animal
			break;
		case 5:
			//consultar atendimentos futuros
			break;
		}
		
		
		//String nome, LocalDate dataNascimento, String tutor, String observacao, boolean castrado,
		//cachorro: char porte, String raça, String cor, double peso
		//gato: String tipo, String cor, char pelagem, double peso
		
		entrada.close();
	}
}
