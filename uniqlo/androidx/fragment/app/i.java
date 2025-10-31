package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.c1;
import androidx.fragment.app.d;
import r0.e;

/* compiled from: DefaultSpecialEffectsController.java */
/* loaded from: classes.dex */
public final class i implements e.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f3462a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3463b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d.b f3464c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1.e f3465d;

    public i(View view, ViewGroup viewGroup, d.b bVar, c1.e eVar) {
        this.f3462a = view;
        this.f3463b = viewGroup;
        this.f3464c = bVar;
        this.f3465d = eVar;
    }

    @Override // r0.e.b
    public final void onCancel() {
        View view = this.f3462a;
        view.clearAnimation();
        this.f3463b.endViewTransition(view);
        this.f3464c.a();
        if (h0.H(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f3465d + " has been cancelled.");
        }
    }
}
