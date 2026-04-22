public class Main {
    public static void main(String[] args) {
        Empregado [] empregado = new Empregado[4];

        empregado [0] =  new EmpregadoComissionado(1, "Selmini",355000,15);
        empregado [1] = new EmpregadoHorista(2,"Nivaldo" , 160, 250);
        empregado [2] =  new EmpregadoComissionado(3, "Maria",5000,20);
        empregado [3] = new EmpregadoHorista(4,"Ana" , 160, 300);

        //for tradicional
        for (int i = 0; i < empregado.length; i++) {
            System.out.println(empregado[i].matricula);
            System.out.println(empregado[i].nome);
            System.out.println(empregado[i].calcularSalario());
            System.out.println();
        }


    }
}
