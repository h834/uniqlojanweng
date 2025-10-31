package kj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataModule_ProvideObserveOnSchedulerFactory.java */
/* loaded from: classes2.dex */
public final class c3 implements lp.b<wq.o> {

    /* compiled from: DataModule_ProvideObserveOnSchedulerFactory.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final c3 f20919a = new c3();
    }

    @Override // wr.a
    public final Object get() {
        wq.o a10 = vq.b.a();
        Intrinsics.checkNotNullExpressionValue(a10, "mainThread(...)");
        return a10;
    }
}
