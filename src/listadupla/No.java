package listadupla;

public class No {
   double valor;
   No ant;
   No prox;

   public No(double valor) {
      this.valor = valor;
      this.ant = null;
      this.prox = null;
   }

   public double getValor() {
      return this.valor;
   }

   public void setValor(double valor) {
      this.valor = valor;
   }

   public No getAnt() {
      return this.ant;
   }

   public void setAnt(No inicio) {
      this.ant = inicio;
   }

   public No getProx() {
      return this.prox;
   }

   public void setProx(No fim) {
      this.prox = fim;
   }
}
