package r8;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductStylesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class w1<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f29464a;

    public w1(String str) {
        this.f29464a = str;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        return Intrinsics.a(((Pair) obj).f21784a, this.f29464a);
    }
}
