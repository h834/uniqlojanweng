package k8;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MessageDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class e<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f20618a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Integer f20619b;

    public e(Integer num, String str) {
        this.f20618a = str;
        this.f20619b = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        boolean z11;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        Boolean bool = (Boolean) pair.f21784a;
        Long l10 = (Long) pair.f21785b;
        long currentTimeMillis = System.currentTimeMillis();
        long j10 = currentTimeMillis - 86400000;
        kotlin.ranges.e eVar = new kotlin.ranges.e(j10, currentTimeMillis + 86400000);
        Intrinsics.c(l10);
        long longValue = l10.longValue();
        boolean z12 = true;
        if (j10 <= longValue && longValue <= eVar.f21812b) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f20618a == null && this.f20619b == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (bool.booleanValue() || !z10 || !z11) {
            z12 = false;
        }
        return Boolean.valueOf(z12);
    }
}
