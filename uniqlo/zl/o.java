package zl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: KeywordProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class o<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f38839a;

    public o(n nVar) {
        this.f38839a = nVar;
    }

    @Override // yq.k
    public final boolean test(Object obj) {
        boolean z10;
        String str = (String) obj;
        if (this.f38839a.f38816s1) {
            return true;
        }
        Intrinsics.c(str);
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return true;
        }
        return false;
    }
}
