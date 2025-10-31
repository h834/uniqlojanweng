package ql;

import gk.o;
import gk.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;

/* compiled from: OrderStatusViewModel.kt */
/* loaded from: classes2.dex */
public final class g extends j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f28540a;

    /* compiled from: OrderStatusViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28541a;

        static {
            int[] iArr = new int[o.a.values().length];
            try {
                iArr[o.a.EC_TOKEN_EXPIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f28541a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar) {
        super(1);
        this.f28540a = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        o.a b9;
        Throwable it = th2;
        Intrinsics.checkNotNullParameter(it, "it");
        b9 = p.b(it, o.a.DEFAULT);
        if (a.f28541a[b9.ordinal()] == 1) {
            this.f28540a.f28547t.s(true);
        }
        return Unit.f21786a;
    }
}
