package h9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class b0 implements yq.j, yq.k {

    /* renamed from: a, reason: collision with root package name */
    public static final b0 f15634a = new b0();

    /* renamed from: b, reason: collision with root package name */
    public static final b0 f15635b = new b0();

    @Override // yq.j
    public Object apply(Object obj) {
        int i10;
        k9.c cVar = (k9.c) obj;
        List<k9.f> a10 = cVar.a();
        int i11 = 0;
        if (a10 != null) {
            i10 = a10.size();
        } else {
            i10 = 0;
        }
        List<k9.k> b9 = cVar.b();
        if (b9 != null) {
            i11 = b9.size();
        }
        return Integer.valueOf(i10 + i11);
    }

    @Override // yq.k
    public boolean test(Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isEmpty();
    }
}
