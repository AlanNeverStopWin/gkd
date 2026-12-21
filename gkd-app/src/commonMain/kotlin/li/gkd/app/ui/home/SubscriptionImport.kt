package li.gkd.app.ui.home

import li.gkd.app.subscription.SubscriptionRepository
import li.gkd.app.subscription.SubscriptionResult
import li.gkd.app.storage.FileSource
import li.gkd.app.storage.readFileBytes
import li.gkd.app.ui.share.launchUi
import li.gkd.app.util.ToastUtils

fun HomeViewModel.importSubscriptionFile(source: FileSource) {
    scope.launchUi {
        val result =
            try {
                SubscriptionRepository.importLocal(readFileBytes(source))
            } catch (e: Exception) {
                SubscriptionResult.Failure(SubscriptionResult.FailureReason.Parse, cause = e)
            }
        result.message()?.let { ToastUtils.show(it) }
    }
}
