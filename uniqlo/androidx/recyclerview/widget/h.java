package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: DefaultItemAnimator.java */
/* loaded from: classes.dex */
public final class h extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.d0 f5701a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f5702b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f5703c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f5704d;

    public h(View view, ViewPropertyAnimator viewPropertyAnimator, l lVar, RecyclerView.d0 d0Var) {
        this.f5704d = lVar;
        this.f5701a = d0Var;
        this.f5702b = view;
        this.f5703c = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f5702b.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f5703c.setListener(null);
        l lVar = this.f5704d;
        RecyclerView.d0 d0Var = this.f5701a;
        lVar.c(d0Var);
        lVar.f5726o.remove(d0Var);
        lVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f5704d.getClass();
    }
}
