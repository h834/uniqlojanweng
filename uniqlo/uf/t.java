package uf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import uf.v;

/* compiled from: SwipeDismissTouchListener.java */
/* loaded from: classes2.dex */
public final class t extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f32547a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32548b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f32549c;

    public t(v vVar, ViewGroup.LayoutParams layoutParams, int i10) {
        this.f32549c = vVar;
        this.f32547a = layoutParams;
        this.f32548b = i10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        v vVar = this.f32549c;
        v.a aVar = vVar.f32557f;
        View view = vVar.f32556e;
        Object obj = vVar.f32563t;
        vf.c cVar = ((h) aVar).f32520a;
        if (cVar.c() != null) {
            cVar.c().onClick(view);
        }
        vVar.f32556e.setAlpha(1.0f);
        vVar.f32556e.setTranslationX(0.0f);
        int i10 = this.f32548b;
        ViewGroup.LayoutParams layoutParams = this.f32547a;
        layoutParams.height = i10;
        vVar.f32556e.setLayoutParams(layoutParams);
    }
}
