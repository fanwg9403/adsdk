package com.wishfox.foxsdk.ad;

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
