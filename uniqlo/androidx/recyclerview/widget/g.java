package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: DefaultItemAnimator.java */
/* loaded from: classes.dex */
public final class g extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.d0 f5697a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f5698b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f5699c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f5700d;

    public g(View view, ViewPropertyAnimator viewPropertyAnimator, l lVar, RecyclerView.d0 d0Var) {
        this.f5700d = lVar;
        this.f5697a = d0Var;
        this.f5698b = viewPropertyAnimator;
        this.f5699c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f5698b.setListener(null);
        this.f5699c.setAlpha(1.0f);
        l lVar = this.f5700d;
        RecyclerView.d0 d0Var = this.f5697a;
        lVar.c(d0Var);
        lVar.f5728q.remove(d0Var);
        lVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f5700d.getClass();
    }
}
