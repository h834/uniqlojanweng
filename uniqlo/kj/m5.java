package kj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: NetworkModule_ProvideRetrofitFactoryFactory.java */
/* loaded from: classes2.dex */
public final class m5 implements lp.b<p6> {

    /* compiled from: NetworkModule_ProvideRetrofitFactoryFactory.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final m5 f21139a = new m5();
    }

    @Override // wr.a
    public final Object get() {
        st.g gVar = new st.g();
        Intrinsics.checkNotNullExpressionValue(gVar, "create(...)");
        tt.a aVar = new tt.a(new jh.h());
        Intrinsics.checkNotNullExpressionValue(aVar, "create(...)");
        return new p6(gVar, aVar);
    }
}
