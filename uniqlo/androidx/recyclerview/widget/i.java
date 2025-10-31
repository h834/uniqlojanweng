package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: DefaultItemAnimator.java */
/* loaded from: classes.dex */
public final class i extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.d0 f5705a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5706b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f5707c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5708d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f5709e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f5710f;

    public i(l lVar, RecyclerView.d0 d0Var, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
        this.f5710f = lVar;
        this.f5705a = d0Var;
        this.f5706b = i10;
        this.f5707c = view;
        this.f5708d = i11;
        this.f5709e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i10 = this.f5706b;
        View view = this.f5707c;
        if (i10 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f5708d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f5709e.setListener(null);
        l lVar = this.f5710f;
        RecyclerView.d0 d0Var = this.f5705a;
        lVar.c(d0Var);
        lVar.f5727p.remove(d0Var);
        lVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f5710f.getClass();
    }
}
