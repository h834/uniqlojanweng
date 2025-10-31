package com.uniqlo.ja.catalogue.screen.storelist;

import ar.a;
import com.uniqlo.ja.catalogue.screen.storelist.StoreListUseCaseImpl;
import gk.o;
import hr.r;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class j<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final j<T, R> f10801a = new j<>();

    @Override // yq.j
    public final Object apply(Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        return new r(new a.l(new StoreListUseCaseImpl.StoreFetchException(throwable, o.a.LOCATION)));
    }
}
