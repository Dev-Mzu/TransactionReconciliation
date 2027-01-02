import Status.*

import scala.annotation.tailrec

def printTransactions(transactions: List[Transaction]): Unit =
  //while list is not empty
  //get head, add to string, remove head
  @tailrec
  def buildList(transList: List[Transaction], output: String): String =
    if (transList.isEmpty) output
    else
      val head = transList.head
      val currTransaction = s"${head.transId},${head.amount},${head.status}"
      buildList(transList.tail,output + currTransaction + "\n")
  println(  buildList(transactions,""))

object Main extends App {
  val trans1 = new Transaction("T1000",PENDING,300)
  //println(trans1.toString())

  val nedbank = new Bank("Nedbank")
  printTransactions(nedbank.getTransactions)
  //val stripe = new PaymentProcessor("Stripe")

}

class Bank(val sourceName: String) extends TransactionSource(sourceName) {
  def getTransactions: List[Transaction] =
    getTransactions("bank_transactions.csv")
}

class PaymentProcessor(val sourceName: String) extends TransactionSource(sourceName) {
  def getTransactions: List[Transaction] =
    getTransactions("processor_transactions.csv")
}
