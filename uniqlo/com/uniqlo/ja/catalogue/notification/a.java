package com.uniqlo.ja.catalogue.notification;

import com.uniqlo.ja.catalogue.notification.FcmWorker;
import kj.k;
import lp.b;
import lp.d;
import nj.h;

/* compiled from: FcmWorker_Factory_Factory.java */
/* loaded from: classes2.dex */
public final class a implements b<FcmWorker.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<h> f10658a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<hj.b> f10659b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<q8.a> f10660c;

    public a(k kVar, d dVar, d dVar2) {
        this.f10658a = kVar;
        this.f10659b = dVar;
        this.f10660c = dVar2;
    }

    @Override // wr.a
    public final Object get() {
        return new FcmWorker.a(this.f10658a, this.f10659b.get(), this.f10660c.get());
    }
}
