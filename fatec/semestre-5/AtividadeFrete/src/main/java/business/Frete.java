package business;

public class Frete {
	/*Autor: Bruno Wai Lu*/
	private float peso, distancia, custo;
	private String modalidade;
	
	public Frete(float peso, float distancia, String modalidade)
	{
		this.peso = peso;
		this.distancia = distancia;
		this.modalidade = modalidade;
		calculaCusto();
	}

	public float getCusto() {
		return custo;
	}

	public void calculaCusto() {
		custo = (float) ((peso * 2) + (distancia * 0.1));
		if (modalidade.equals("Expressa"))
		{
			custo += (custo * 0.5);
		}
	}

	public float getPeso() {
		return peso;
	}

	public float getDistancia() {
		return distancia;
	}

	public String getModalidade() {
		return modalidade;
	}
	
	
}
