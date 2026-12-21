package li.gkd.app.network

// Real requests determine reachability; no unrelated host gates them.
// Offline build: the manifest ships without INTERNET, so never attempt a request.
actual fun isNetworkRequestAllowed(): Boolean = false
