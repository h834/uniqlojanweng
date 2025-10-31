package zl;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class w0<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f38973a;

    public w0(String str) {
        this.f38973a = str;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.a(it.f21784a, this.f38973a);
    }
}
