package ir;

import ar.a;

/* compiled from: SingleOnErrorComplete.java */
/* loaded from: classes2.dex */
public final class q<T> extends wq.g<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.p<T> f17511a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.k<? super Throwable> f17512b;

    public q(wq.p pVar) {
        a.n nVar = ar.a.f6231f;
        this.f17511a = pVar;
        this.f17512b = nVar;
    }

    @Override // wq.g
    public final void e(wq.h<? super T> hVar) {
        this.f17511a.c(new fr.f(hVar, this.f17512b));
    }
}
