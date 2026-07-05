package br.edu.ifpb.ads.foodjava.model;

public class ResumoDiario {

        private int totalPedidos;
        private double faturamento;

        public ResumoDiario() {
        }

        public ResumoDiario(int totalPedidos,
                            double faturamento) {

            this.totalPedidos = totalPedidos;
            this.faturamento = faturamento;
        }

        public int getTotalPedidos() {
            return totalPedidos;
        }

        public void setTotalPedidos(int totalPedidos) {
            this.totalPedidos = totalPedidos;
        }

        public double getFaturamento() {
            return faturamento;
        }

        public void setFaturamento(double faturamento) {
            this.faturamento = faturamento;
        }
}
