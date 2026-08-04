package dio.budgeting.application;

import dio.budgeting.application.input.PersistTransactionInput;
import dio.budgeting.application.output.TransactionOutput;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import dio.budgeting.infrastructure.logging.ToolExecutionLogger;
import org.springframework.stereotype.Service;

@Service
public class PersistTransactionUseCase {
    private final TransactionRepository transactionRepository;
    private final ToolExecutionLogger toolExecutionLogger;
public PersistTransactionUseCase(
            TransactionRepository transactionRepository,
            ToolExecutionLogger toolExecutionLogger) {

        this.transactionRepository = transactionRepository;
        this.toolExecutionLogger = toolExecutionLogger;
    }

    @Tool(name = "persist-transaction", description = "Persiste uma nova transação financeira")
    public TransactionOutput execute(PersistTransactionInput input) {

        long startTime = toolExecutionLogger.start("persist-transaction");

        try {
        var transaction = transactionRepository.save(
                new Transaction(input.description(), input.amount(), input.category()));

        return TransactionOutput.from(transaction);

        } catch (Exception e) {

            toolExecutionLogger.error("persist-transaction", startTime, e);

            throw e;
        } finally {

            toolExecutionLogger.success("persist-transaction", startTime);
        }
    }
}
