package v8;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class f<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f33118a;

    public f(String str) {
        this.f33118a = str;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        return Intrinsics.a(((Pair) obj).f21784a, this.f33118a);
    }
}
