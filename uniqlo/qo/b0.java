package qo;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class b0 implements yq.j, yq.k {

    /* renamed from: a, reason: collision with root package name */
    public static final b0 f28637a = new b0();

    /* renamed from: b, reason: collision with root package name */
    public static final b0 f28638b = new b0();

    @Override // yq.j
    public Object apply(Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        return pair.f21784a;
    }

    @Override // yq.k
    public boolean test(Object obj) {
        if (((Number) obj).longValue() <= 40) {
            return true;
        }
        return false;
    }
}
