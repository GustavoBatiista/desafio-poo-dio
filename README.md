🚀 Desafio: Programação Orientada a Objetos na Prática (Java)

Este projeto é baseado no desafio “Aprenda na Prática Programação Orientada a Objetos”, proposto pela Digital Innovation One, e tem como objetivo praticar os pilares da Programação Orientada a Objetos em Java.

Além da implementação base do desafio, este repositório contém alterações e evoluções próprias, feitas com o objetivo de fixar os conceitos estudados e aplicar novos aprendizados na prática.

🎯 Objetivo das Alterações

Após concluir a implementação original, optei por evoluir o código, adicionando uma nova regra de negócio para reforçar meu entendimento sobre:

Abstração

Herança

Polimorfismo

Encapsulamento

As mudanças realizadas não fazem parte do desafio original, mas foram pensadas para explorar o domínio e testar como o sistema se comporta com novas regras.

🔧 Alterações Implementadas
➕ Adição da Modalidade do Conteúdo

Foi adicionada a informação de modalidade aos conteúdos, indicando se um Curso ou Mentoria é:

ONLINE

PRESENCIAL

Essa informação passou a fazer parte do domínio, sendo comum a todos os tipos de conteúdo.

➕ Nova Regra de Cálculo de XP

Com a adição da modalidade, o cálculo de XP foi ajustado:

O XP base continua sendo calculado por Curso e Mentoria

A modalidade passou a influenciar o valor final do XP

Conteúdos presenciais geram mais XP do que conteúdos online, simulando uma regra de negócio real.

➕ Ajustes no Modelo de Domínio

Para suportar a nova regra:

A modalidade passou a ser obrigatória na criação do conteúdo

O cálculo de XP foi centralizado para evitar duplicação

O sistema continua funcionando de forma polimórfica, sem distinção entre tipos de conteúdo no uso

Esses ajustes foram realizados para manter o código organizado mesmo após a inclusão de novas funcionalidades.

🧠 O que foi aprendido com essas alterações

Com essa evolução do projeto, foi possível reforçar na prática:

Como estender um domínio existente sem quebrar o código

Como aplicar herança e polimorfismo em novas regras

Como pequenas mudanças exigem decisões de modelagem

Como evitar duplicação ao adicionar novas funcionalidades

🛠 Tecnologias Utilizadas

Java

Programação Orientada a Objetos

Git e GitHub

📌 Considerações Finais

Este repositório representa não apenas a resolução do desafio, mas também um exercício de evolução de código, aplicando conceitos aprendidos durante os estudos de Java e POO.

O foco foi experimentar, errar, ajustar e aprender, adicionando novas regras ao sistema original.
