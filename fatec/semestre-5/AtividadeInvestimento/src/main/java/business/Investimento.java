package business;
/* ALUNOS: BRUNO WAI LU E MARCELO AZEVEDO*/
public class Investimento 
{
	private float capital, taxa;
	private int tempo;
	
	public Investimento(float capital, int tempo, String tipo)
	{
		this.capital = capital;		
		this.tempo = tempo;
		
		switch(tipo) {
		case "Poupanca":
			taxa = (float) 0.38 / 100;
			break;
		case "CDI":
			taxa = (float) 0.53 / 100;
			break;
		case "TesouroDireto":
			taxa = (float) 0.65 / 100;
			break;
		}
	}

	public float getCapital() {
		return capital;
	}
	
	public float getMontante()
	{
		float montante = 0;
		
		/*
		 * Poupança: 0.38% ao mês; 
		 * CDI: 0.53% ao mês; 
		 * Tesouro Direto: 0.65% ao mês.
		 */
		montante = (float) Math.pow(taxa + 1, tempo);
		montante *= capital;
		return montante;
	}
}
