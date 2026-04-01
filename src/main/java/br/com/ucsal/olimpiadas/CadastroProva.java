package br.com.ucsal.olimpiadas;

public class CadastroProva implements ICadastro {

    @Override
    public void cadastrar() {
        System.out.print("Título da prova: ");
        var titulo = EntradaUtil.lerLinha();

        if (titulo == null || titulo.isBlank()) {
            System.out.println("título inválido");
            return;
        }

        var prova = new Prova(titulo);
        prova.setId(App.proximaProvaId++);

        App.provas.add(prova);
        System.out.println("Prova criada: " + prova.getId());
    }

    public static Long escolher() {
    System.out.println("\nProvas:");
    for (var p : App.provas) {
        System.out.printf("  %d) %s%n", p.getId(), p.getTitulo());
    }
    System.out.print("Escolha o id da prova: ");

    try {
        long id = Long.parseLong(EntradaUtil.lerLinha());
        boolean existe = App.provas.stream().anyMatch(p -> p.getId() == id);
        if (!existe) {
            System.out.println("id inválido");
            return null;
        }
        return id;
    } catch (Exception e) {
        System.out.println("entrada inválida");
        return null;
    }
}

}
