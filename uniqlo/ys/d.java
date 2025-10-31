package ys;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BufferedChannel.kt */
/* loaded from: classes2.dex */
public final /* synthetic */ class d extends ms.i implements Function2<Long, k<Object>, k<Object>> {

    /* renamed from: q, reason: collision with root package name */
    public static final d f37778q = new d();

    public d() {
        super(2, e.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final k<Object> invoke(Long l10, k<Object> kVar) {
        long longValue = l10.longValue();
        k<Object> kVar2 = kVar;
        k<Object> kVar3 = e.f37779a;
        b<Object> bVar = kVar2.f37804e;
        Intrinsics.c(bVar);
        return new k<>(longValue, kVar2, bVar, 0);
    }
}
