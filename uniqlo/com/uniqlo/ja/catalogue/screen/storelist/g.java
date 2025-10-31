package com.uniqlo.ja.catalogue.screen.storelist;

import com.uniqlo.ja.catalogue.screen.storelist.StoreListUseCaseImpl;
import gk.o;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import pm.d0;

/* compiled from: StoreListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class g<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StoreListUseCaseImpl f10787a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10788b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10789c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f10790d;

    public g(StoreListUseCaseImpl storeListUseCaseImpl, String str, int i10, String str2) {
        this.f10787a = storeListUseCaseImpl;
        this.f10788b = str;
        this.f10789c = i10;
        this.f10790d = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.e
    public final void accept(Object obj) {
        Pair pair;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof StoreListUseCaseImpl.StoreFetchException) {
            StoreListUseCaseImpl.StoreFetchException storeFetchException = (StoreListUseCaseImpl.StoreFetchException) it;
            pair = new Pair(storeFetchException.f10684a, storeFetchException.f10685b);
        } else {
            pair = new Pair(it, o.a.DEFAULT);
        }
        Throwable th2 = (Throwable) pair.f21784a;
        o.a aVar = (o.a) pair.f21785b;
        String str = this.f10788b;
        StoreListUseCaseImpl storeListUseCaseImpl = this.f10787a;
        StoreListUseCaseImpl.I5(storeListUseCaseImpl, th2, aVar, new d0(storeListUseCaseImpl, str, this.f10789c, this.f10790d));
    }
}
