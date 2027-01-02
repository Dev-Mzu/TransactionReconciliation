import java.io.File
import com.github.tototoshi.csv._

abstract class TransactionSource(val source: String) {
  def getTransactions(csvFile: String): List[Transaction] =
    val reader = CSVReader.open(new File(csvFile))
    val allRows = reader.allWithHeaders()
    var transactions: List[Transaction] = List.empty
    allRows.foreach(row =>
      val transId = row("id")
      val amount = row("amount")
      val status = row("status")
      val newTransaction = new Transaction(transId,Status.valueOf(status),amount.trim.toDouble)
      transactions = newTransaction :: transactions
    )
    transactions.reverse
}
