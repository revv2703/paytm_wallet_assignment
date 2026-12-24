package com.payzo.wallet.service.transfer;

import com.payzo.wallet.common.dto.CreateTransferRequest;
import com.payzo.wallet.common.dto.TransferResponse;

public interface TransferService {

    TransferResponse createTransfer(CreateTransferRequest request);

    TransferResponse getTransfer(String id);
}
