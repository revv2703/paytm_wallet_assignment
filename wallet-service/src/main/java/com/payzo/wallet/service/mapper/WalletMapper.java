package com.payzo.wallet.service.mapper;

import com.payzo.wallet.common.dto.WalletResponse;
import com.payzo.wallet.common.util.Constants;
import com.payzo.wallet.core.entity.WalletEntity;

public final class WalletMapper {

    private WalletMapper() {
    }

    public static WalletResponse toResponse(WalletEntity wallet) {
        if (wallet == null) {
            return null;
        }
        return new WalletResponse(
                wallet.getWalletId(),
                wallet.getUserId(),
                wallet.getBalancePaise(),
                Constants.WALLET_STATUS_ACTIVE
        );
    }
}
