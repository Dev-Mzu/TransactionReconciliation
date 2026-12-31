import Status.*

import scala.annotation.tailrec
import scala.language.postfixOps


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
  printTransactions(nedbank.getTransactions())
  //val stripe = new PaymentProcessor("Stripe")


}

//what if I want to inject the source at runtime like reading from a file
class Bank(val sourceName: String) extends TransactionSource(sourceName) {
  override def getTransactions(): List[Transaction] = {
    val transactionList = List.empty[Transaction]
    val trans1 = new Transaction("TX006",PENDING,500)
    val trans2 = new Transaction("TX007",COMPLETED,100)
    val trans3 = new Transaction("TX008",COMPLETED,1200)
    val transList = trans1 :: transactionList
    val transList2 = trans2 :: transList
    val transList3 = trans3 :: transList2
    transList3.reverse
  }
}

//class PaymentProcessor(val sourceName: String) extends TransactionSource(sourceName)
