package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;

/* compiled from: DefaultItemAnimator.java */
/* loaded from: classes.dex */
public final class j extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l.a f5711a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f5712b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f5713c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f5714d;

    public j(l lVar, l.a aVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f5714d = lVar;
        this.f5711a = aVar;
        this.f5712b = viewPropertyAnimator;
        this.f5713c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f5712b.setListener(null);
        View view = this.f5713c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        l.a aVar = this.f5711a;
        RecyclerView.d0 d0Var = aVar.f5730a;
        l lVar = this.f5714d;
        lVar.c(d0Var);
        lVar.f5729r.remove(aVar.f5730a);
        lVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        RecyclerView.d0 d0Var = this.f5711a.f5730a;
        this.f5714d.getClass();
    }
}
