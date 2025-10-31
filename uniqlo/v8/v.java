package v8;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class v<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f33189a;

    public v(String str) {
        this.f33189a = str;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        return Intrinsics.a(((Pair) obj).f21784a, this.f33189a);
    }
}
