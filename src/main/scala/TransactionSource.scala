abstract class TransactionSource(val source: String) {
  def getTransactions(csvFilePath: String): List[Transaction]
}
//get csv as input
//
