package y4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: Transition.java */
/* loaded from: classes.dex */
public final class x extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w.b f36650a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f36651b;

    public x(w wVar, w.b bVar) {
        this.f36651b = wVar;
        this.f36650a = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f36650a.remove(animator);
        this.f36651b.f36641w.remove(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f36651b.f36641w.add(animator);
    }
}
