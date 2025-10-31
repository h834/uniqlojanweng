package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.d;

/* compiled from: FloatingActionButtonImpl.java */
/* loaded from: classes2.dex */
public final class c extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f9330a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.g f9331b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f9332c;

    public c(d dVar, boolean z10, a aVar) {
        this.f9332c = dVar;
        this.f9330a = z10;
        this.f9331b = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        d dVar = this.f9332c;
        dVar.f9349r = 0;
        dVar.f9343l = null;
        d.g gVar = this.f9331b;
        if (gVar != null) {
            ((a) gVar).f9324a.b();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        d dVar = this.f9332c;
        dVar.f9352v.b(0, this.f9330a);
        dVar.f9349r = 2;
        dVar.f9343l = animator;
    }
}
