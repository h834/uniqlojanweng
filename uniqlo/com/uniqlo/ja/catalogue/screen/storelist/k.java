package com.uniqlo.ja.catalogue.screen.storelist;

import com.uniqlo.ja.catalogue.screen.storelist.StoreListUseCaseImpl;
import gk.o;
import gk.p;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class k<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final k<T, R> f10802a = new k<>();

    @Override // yq.j
    public final Object apply(Object obj) {
        o.a b9;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        b9 = p.b(throwable, o.a.DEFAULT);
        o.a aVar = o.a.ACCESS_RESTRICTION;
        if (b9 != aVar) {
            aVar = o.a.INVENTORY;
        }
        return wq.b.i(new StoreListUseCaseImpl.StoreFetchException(throwable, aVar));
    }
}
