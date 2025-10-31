package an;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.TimerTask;

/* compiled from: Timer.kt */
/* loaded from: classes2.dex */
public final class h1 extends TimerTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f1507a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f1508b;

    public h1(WeakReference weakReference, i1 i1Var) {
        this.f1507a = weakReference;
        this.f1508b = i1Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        Context context = (Context) this.f1507a.get();
        if (context != null) {
            i1 i1Var = this.f1508b;
            i1Var.getClass();
            i1Var.d(i1.b(context));
        }
    }
}
