package r8;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductStylesDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class p2<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f29373a;

    public p2(String str) {
        this.f29373a = str;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        return Intrinsics.a(((Pair) obj).f21784a, this.f29373a);
    }
}
