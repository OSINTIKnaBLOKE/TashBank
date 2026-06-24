package inum;

public enum transactionStatus {
    SUCCESS,                // операция прошла успешно
    INSUFFICIENT_FIND,      // недостаточно средств
    INVALID_AMOUNT,         // неверное сумма
    LIMIT_EXCEEDED          // Превышен лимит на разовое снятие
}