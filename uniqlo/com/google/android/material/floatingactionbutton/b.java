package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.d;

/* compiled from: FloatingActionButtonImpl.java */
/* loaded from: classes2.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public boolean f9326a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9327b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d.g f9328c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f9329d;

    public b(d dVar, boolean z10, a aVar) {
        this.f9329d = dVar;
        this.f9327b = z10;
        this.f9328c = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f9326a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i10;
        d dVar = this.f9329d;
        dVar.f9349r = 0;
        dVar.f9343l = null;
        if (!this.f9326a) {
            boolean z10 = this.f9327b;
            if (z10) {
                i10 = 8;
            } else {
                i10 = 4;
            }
            dVar.f9352v.b(i10, z10);
            d.g gVar = this.f9328c;
            if (gVar != null) {
                a aVar = (a) gVar;
                aVar.f9324a.a(aVar.f9325b);
            }
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        d dVar = this.f9329d;
        dVar.f9352v.b(0, this.f9327b);
        dVar.f9349r = 1;
        dVar.f9343l = animator;
        this.f9326a = false;
    }
}
