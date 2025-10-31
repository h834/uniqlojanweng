package rk;

import ak.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class k0 extends ms.j implements Function1<d.c, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f29777a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(String str) {
        super(1);
        this.f29777a = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(d.c cVar) {
        d.c it = cVar;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(kotlin.text.n.j(it.f1161b, this.f29777a, true));
    }
}
