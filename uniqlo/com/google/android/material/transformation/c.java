package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import pc.d;

/* compiled from: FabTransformationBehavior.java */
/* loaded from: classes2.dex */
public final class c extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f9673a;

    public c(d dVar) {
        this.f9673a = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        d dVar = this.f9673a;
        d.C0371d revealInfo = dVar.getRevealInfo();
        revealInfo.f27374c = Float.MAX_VALUE;
        dVar.setRevealInfo(revealInfo);
    }
}
