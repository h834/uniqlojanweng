package vf;

import android.view.LayoutInflater;
import uf.n;

/* compiled from: ModalBindingWrapper_Factory.java */
/* loaded from: classes2.dex */
public final class i implements wr.a {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<n> f33426a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<LayoutInflater> f33427b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<eg.i> f33428c;

    public i(wr.a<n> aVar, wr.a<LayoutInflater> aVar2, wr.a<eg.i> aVar3) {
        this.f33426a = aVar;
        this.f33427b = aVar2;
        this.f33428c = aVar3;
    }

    @Override // wr.a
    public final Object get() {
        return new h(this.f33426a.get(), this.f33427b.get(), this.f33428c.get());
    }
}
