package vf;

import android.view.LayoutInflater;
import uf.n;

/* compiled from: ImageBindingWrapper_Factory.java */
/* loaded from: classes2.dex */
public final class g implements wr.a {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<n> f33413a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<LayoutInflater> f33414b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<eg.i> f33415c;

    public g(wr.a aVar, wr.a aVar2, uf.g gVar) {
        this.f33413a = aVar;
        this.f33414b = aVar2;
        this.f33415c = gVar;
    }

    @Override // wr.a
    public final Object get() {
        return new f(this.f33413a.get(), this.f33414b.get(), this.f33415c.get());
    }
}
