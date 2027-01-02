enum Status(val label:String) {
  case COMPLETED extends Status("COMPLETED")
  case PENDING extends Status("PENDING")
  case FAILED extends Status("FAILED")
}

class Transaction(val transId: String,val status: Status,val amount: Double) {

  override def toString: String =
    s"Transation $transId of amount: R$amount has status $status"
}

//We are trying to reconcile transactions between 2 systems
//we want to read transactions from data sources
//find matching IDs - may be have a nested loop using bank A's curr ID to search processor's ID list
//when we find a match
//we check if the statuses match
//then we check if the amounts match
//key:
//what do we do if the statuses don't match?
//check the if the amounts match?
  //if amounts match then contact customer or try pull funds from account
  //else if amounts don't match, we must take the payment processor's amount because that is the amount we believe to be accuarate
//if statuses don't match, what to do?
//if bank says successful then payment processor must also say successful even if it is Pending.
//if bank says succesful and pp says FAILED, then message must be sent to the bank?
//if bank says pending then pp must also say pending even if pp was saying failed.
//if bank says pending and pp says completed then we switch to pending
//if bank says failed and pp says anything else then it must also be failed

/*
  There are two kinds of mismatch or discrepancy
  Status discrepancy and an amount discrepancy
  I want to make the bank authoritative over most of the system
  If there is a missing payment or then the payment processor is authoritative
  For example if payment processor initiates a payment but the bank has no record of that then the bank must initiate that payment or it must be flagged as a critical discrepancy

  EVERY amount must be validated

  //different cases - COMPLETED, PENDING & FAILED
  bank A says COMPLETED and payment processor says COMPLETED - RECONCILED => check if amounts match
  bank A says COMPLETED and pp says PENDING - Status discrepancy, communicate that payment is still being processed perhaps. Flag it as Yellow, check after 2 business days.
  bank A says COMPLETED and pp says FAILED - major discrepancy
  bank A says PENDING and pp says COMPLETED - sounds okay, just check after 2 days
  bank A says PENDING and pp says PENDING - RECONCILED => check if amounts match
  bank A says PENDING and pp says FAILED - major discrepancy
  bank A says FAILED and pp says COMPLETED - major discrepancy
  bank A says FAILED and pp says PENDING - awaiting confirmation
  bank A says FAILED and pp says FAILED - RECONCILED
 */