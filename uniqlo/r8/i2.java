package r8;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductStylesDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class i2<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f29241a;

    public i2(String str) {
        this.f29241a = str;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        return Intrinsics.a(((Pair) obj).f21784a, this.f29241a);
    }
}
