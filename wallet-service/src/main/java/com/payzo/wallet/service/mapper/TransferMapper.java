package com.payzo.wallet.service.mapper;

import com.payzo.wallet.common.dto.TransferResponse;
import com.payzo.wallet.core.entity.TransferEntity;

public final class TransferMapper {

    private TransferMapper() {
    }

    public static TransferResponse toResponse(TransferEntity transfer) {
        if (transfer == null) {
            return null;
        }
        return new TransferResponse(
                transfer.getTransferId(),
                transfer.getFromWalletId(),
                transfer.getToWalletId(),
                transfer.getAmountPaise(),
                transfer.getStatus(),
                transfer.getIdempotencyKey(),
                transfer.getDeclinedReason()
        );
    }
}
