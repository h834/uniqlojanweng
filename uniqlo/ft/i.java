package ft;

import kotlin.jvm.functions.Function2;

/* compiled from: Semaphore.kt */
/* loaded from: classes2.dex */
public final /* synthetic */ class i extends ms.i implements Function2<Long, l, l> {

    /* renamed from: q, reason: collision with root package name */
    public static final i f14492q = new i();

    public i() {
        super(2, k.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final l invoke(Long l10, l lVar) {
        int i10 = k.f14500a;
        return new l(l10.longValue(), lVar, 0);
    }
}
