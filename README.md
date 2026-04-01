Bom, consegui aplicar 3 princípios (eu acho).

Princípios aplicados:
S - Single Responsibility Principle
    dei responsabilidade única para cada classe. A App original fazia tudo (Menu, cadastros, lógica, renderização). Após a refatoração, cada responsabilidade ganhou sua própria classe
    ex: MenuUtil, EntradaUtil, CadastroParticipante, AplicacaoProva, etc...

O - Open/Closed Principle (parcial)
    Para adicionar um novo cadastro basta criar uma nova classe que implemente ICadastro, sem mexer nas existentes.

I - Interface Segregation Principle
    A interface Icadastro tem apenas o método cadastrar(). Nenhuma classe é forçada a implementar algo que não usa.