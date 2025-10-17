package listadupla;

public class ListaDuplaEncadeada {
   No inicio = null;
   No fim = null;

   public ListaDuplaEncadeada() {
   }

   public boolean inserePrimeiro(double valor) {
      No aux = new No(valor);
      aux.setAnt(null);
      aux.setProx(null);
      this.fim = aux;
      this.inicio = aux;
      return true;
   }

   public boolean insereInicio(double valor) {
      No aux = new No(valor);
      aux.setAnt(null);
      aux.setProx(this.inicio);
      this.inicio.setAnt(aux);
      this.inicio = aux;
      return true;
   }

   public boolean insereFinal(double valor) {
      No aux = new No(valor);
      aux.setAnt(this.fim);
      aux.setProx(null);
      this.fim.setProx(aux);
      this.fim = aux;
      return true;
   }

   public boolean insereMeio(double valor, int pos) {
      No temp = this.inicio;

      for (int cont = 0; cont < pos - 1; ++cont) {
         
         temp = temp.getProx();
        
      }
   
      No aux = new No(valor);
      aux.setAnt(temp.getAnt());
      aux.setProx(temp);
      temp.getAnt().setProx(aux);
      temp.setAnt(aux);
      return true;
   }
}



