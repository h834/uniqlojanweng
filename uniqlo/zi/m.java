package zi;

import android.os.Handler;
import android.webkit.WebView;
import com.queue_it.androidsdk.QueueITException;
import fo.c1;
import zi.n;

/* compiled from: QueueITEngine.java */
/* loaded from: classes2.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final n f38448a;

    /* renamed from: b, reason: collision with root package name */
    public final r f38449b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.f f38450c;

    public m(androidx.fragment.app.v vVar, String str, String str2, String str3, c1 c1Var, s sVar) {
        a7.g.f344b = new WebView(vVar).getSettings().getUserAgentString();
        this.f38450c = c1Var;
        k kVar = new k(this);
        this.f38448a = new n(vVar, str, str2, str3, new l(this, kVar, sVar.f38490b));
        this.f38449b = new r(vVar, kVar, sVar);
    }

    public final void a() {
        n nVar = this.f38448a;
        if (!nVar.f38458g.getAndSet(true)) {
            nVar.f38460j = new n.b();
            nVar.f38461k = new Handler();
            nVar.f38460j.run();
            return;
        }
        throw new QueueITException();
    }
}
