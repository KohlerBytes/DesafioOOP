class ContaBancaria {
    private var saldo: Double = 0.0
    lateinit var titular: String

    fun depositar(valor: Double) {
        if (valor > 0) {
            saldo += valor
            println("Depósito de R$$valor realizado com sucesso!")
        } else {
            println("Erro: O valor do depósito deve ser maior que zero.")
        }
    }

    fun sacar(valor: Double) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor
            println("Saque de R$$valor realizado com sucesso!")
        } else if (valor <= 0) {
            println("Erro: O valor do saque deve ser maior que zero.")
        } else {
            println("Erro: Saldo insuficiente para o saque.")
        }
    }

    fun buscarSaldo(): Double {
        return saldo
    }
}

fun main() {
    val conta = ContaBancaria()

    println("Digite o nome do titular da conta:")
    conta.titular = readln()

    while (true) {
        println("\nEscolha uma operação:")
        println("1 - Depositar")
        println("2 - Sacar")
        println("3 - Buscar saldo")
        println("4 - Sair")
        print("Opção: ")

        when (readln()) {
            "1" -> {
                print("Digite o valor para depósito: ")
                val valor = readln().toDoubleOrNull() ?: 0.0
                conta.depositar(valor)
            }
            "2" -> {
                print("Digite o valor para saque: ")
                val valor = readln().toDoubleOrNull() ?: 0.0
                conta.sacar(valor)
            }
            "3" -> {
                println("O saldo de ${conta.titular} é de R$${conta.buscarSaldo()}")
            }
            "4" -> {
                println("Encerrando o programa. Até logo!")
                break
            }
            else -> println("Erro: Opção inválida! Escolha 1, 2, 3 ou 4.")
        }
    }
}