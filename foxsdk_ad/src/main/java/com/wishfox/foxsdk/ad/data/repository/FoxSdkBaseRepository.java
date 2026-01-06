package com.wishfox.foxsdk.ad.data.repository;

import com.wishfox.foxsdk.ad.data.model.network.FoxSdkNetworkResult;
import com.wishfox.foxsdk.ad.data.model.FoxSdkBaseResponse;
import com.wishfox.foxsdk.ad.data.network.FoxSdkNetworkExecutor;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Single;

/**
 * 主要功能:
 *
 * @Description:
 * @author: 范为广
 * @date: 2025年12月26日 15:58
 */
public abstract class FoxSdkBaseRepository {

    protected <T> Single<FoxSdkNetworkResult<T>> executeCall(
            FoxSdkNetworkExecutor.FoxSdkApiCall<FoxSdkBaseResponse<T>> call) {
        return FoxSdkNetworkExecutor.execute(call);
    }

    protected <T> Observable<FoxSdkNetworkResult<T>> executeCallAsObservable(
            FoxSdkNetworkExecutor.FoxSdkApiCall<FoxSdkBaseResponse<T>> call) {
        return FoxSdkNetworkExecutor.executeAsObservable(call);
    }
}
