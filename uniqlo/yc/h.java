package yc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: MaterialSideContainerBackHelper.java */
/* loaded from: classes2.dex */
public final class h extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f37499a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37500b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f37501c;

    public h(i iVar, boolean z10, int i10) {
        this.f37501c = iVar;
        this.f37499a = z10;
        this.f37500b = i10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        i iVar = this.f37501c;
        iVar.f37485b.setTranslationX(0.0f);
        iVar.a(0.0f, this.f37500b, this.f37499a);
    }
}
