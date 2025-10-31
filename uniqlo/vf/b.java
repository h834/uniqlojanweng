package vf;

import android.view.LayoutInflater;
import uf.n;

/* compiled from: BannerBindingWrapper_Factory.java */
/* loaded from: classes2.dex */
public final class b implements wr.a {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<n> f33389a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<LayoutInflater> f33390b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<eg.i> f33391c;

    public b(wr.a<n> aVar, wr.a<LayoutInflater> aVar2, wr.a<eg.i> aVar3) {
        this.f33389a = aVar;
        this.f33390b = aVar2;
        this.f33391c = aVar3;
    }

    @Override // wr.a
    public final Object get() {
        return new a(this.f33389a.get(), this.f33390b.get(), this.f33391c.get());
    }
}
