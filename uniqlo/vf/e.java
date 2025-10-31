package vf;

import android.view.LayoutInflater;
import uf.n;

/* compiled from: CardBindingWrapper_Factory.java */
/* loaded from: classes2.dex */
public final class e implements wr.a {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<n> f33406a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<LayoutInflater> f33407b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<eg.i> f33408c;

    public e(wr.a<n> aVar, wr.a<LayoutInflater> aVar2, wr.a<eg.i> aVar3) {
        this.f33406a = aVar;
        this.f33407b = aVar2;
        this.f33408c = aVar3;
    }

    @Override // wr.a
    public final Object get() {
        return new d(this.f33406a.get(), this.f33407b.get(), this.f33408c.get());
    }
}
