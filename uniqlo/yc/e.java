package yc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: MaterialBottomContainerBackHelper.java */
/* loaded from: classes2.dex */
public final class e extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f37497a;

    public e(f fVar) {
        this.f37497a = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        f fVar = this.f37497a;
        fVar.f37485b.setTranslationY(0.0f);
        fVar.b(0.0f);
    }
}
