package zi;

import android.util.Log;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;

/* compiled from: QueueActivityBase.java */
/* loaded from: classes2.dex */
public final class c extends WebChromeClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProgressBar f38423a;

    public c(ProgressBar progressBar) {
        this.f38423a = progressBar;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i10) {
        Log.v("Progress", Integer.toString(i10));
        ProgressBar progressBar = this.f38423a;
        if (i10 < 100) {
            progressBar.setVisibility(0);
        } else {
            progressBar.setVisibility(8);
        }
        progressBar.setProgress(i10);
        super.onProgressChanged(webView, i10);
    }
}
