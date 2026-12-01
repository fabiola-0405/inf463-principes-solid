# INF463 - Principes SOLID (Java)

Implémentation complète des exemples du cours **INF463 : Développement sous Java CMS** (Université de Yaoundé I) pour chacun des 5 principes SOLID (version avant refactoring et version refactorisée).

## Structure du projet

- `src/inf4067/solid/srp/` : **S**ingle Responsibility Principle (`bad` vs `good`)
- `src/inf4067/solid/ocp/` : **O**pen-Closed Principle (`bad` vs `good`)
- `src/inf4067/solid/lsp/` : **L**iskov Substitution Principle (`bad` vs `good`)
- `src/inf4067/solid/isp/` : **I**nterface Segregation Principle (`bad` vs `good`)
- `src/inf4067/solid/dip/` : **D**ependency Inversion Principle (`old` vs `good`)

## Compilation et exécution

```bash
mkdir -p bin
javac -d bin $(find src -name "*.java")

# Exemples refactorisés (conformes SOLID)
java -cp bin inf4067.solid.srp.good.MainSRP
java -cp bin inf4067.solid.ocp.good.Main
java -cp bin inf4067.solid.lsp.good.Mainlsp2
java -cp bin inf4067.solid.isp.good.MainISP
java -cp bin inf4067.solid.dip.good.Main
```
