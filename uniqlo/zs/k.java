package zs;

import ms.y;
import org.jetbrains.annotations.NotNull;

/* compiled from: Errors.kt */
@es.e(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", f = "Errors.kt", l = {156}, m = "catchImpl")
/* loaded from: classes2.dex */
public final class k<T> extends es.c {

    /* renamed from: a, reason: collision with root package name */
    public y f39305a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f39306b;

    /* renamed from: c, reason: collision with root package name */
    public int f39307c;

    public k(cs.a<? super k> aVar) {
        super(aVar);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f39306b = obj;
        this.f39307c |= Integer.MIN_VALUE;
        return g.a(this, null, null);
    }
}
