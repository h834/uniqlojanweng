package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.c1;
import androidx.fragment.app.d;

/* compiled from: DefaultSpecialEffectsController.java */
/* loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3403a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f3404b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f3405c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1.e f3406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d.b f3407e;

    public f(ViewGroup viewGroup, View view, boolean z10, c1.e eVar, d.b bVar) {
        this.f3403a = viewGroup;
        this.f3404b = view;
        this.f3405c = z10;
        this.f3406d = eVar;
        this.f3407e = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f3403a;
        View view = this.f3404b;
        viewGroup.endViewTransition(view);
        boolean z10 = this.f3405c;
        c1.e eVar = this.f3406d;
        if (z10) {
            eVar.f3378a.applyState(view);
        }
        this.f3407e.a();
        if (h0.H(2)) {
            Log.v("FragmentManager", "Animator from operation " + eVar + " has ended.");
        }
    }
}
