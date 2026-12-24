package com.payzo.wallet.service.wallet;

import com.payzo.wallet.common.dto.CreateWalletRequest;
import com.payzo.wallet.common.dto.WalletResponse;

public interface WalletService {

    WalletResponse createOrGetWallet(CreateWalletRequest request);

    WalletResponse getWallet(String id);

    WalletResponse creditWallet(String walletId, long amountPaise);
}
