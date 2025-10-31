package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.c1;
import androidx.fragment.app.d;

/* compiled from: DefaultSpecialEffectsController.java */
/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.C0032d f3488a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1.e f3489b;

    public m(d.C0032d c0032d, c1.e eVar) {
        this.f3488a = c0032d;
        this.f3489b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3488a.a();
        if (h0.H(2)) {
            Log.v("FragmentManager", "Transition for operation " + this.f3489b + "has completed");
        }
    }
}
