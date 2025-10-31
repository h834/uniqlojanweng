package androidx.fragment.app;

import android.animation.Animator;
import android.util.Log;
import androidx.fragment.app.c1;
import r0.e;

/* compiled from: DefaultSpecialEffectsController.java */
/* loaded from: classes.dex */
public final class g implements e.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Animator f3409a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1.e f3410b;

    public g(Animator animator, c1.e eVar) {
        this.f3409a = animator;
        this.f3410b = eVar;
    }

    @Override // r0.e.b
    public final void onCancel() {
        this.f3409a.end();
        if (h0.H(2)) {
            Log.v("FragmentManager", "Animator from operation " + this.f3410b + " has been canceled.");
        }
    }
}
