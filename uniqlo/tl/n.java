package tl;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreModeViewModel.kt */
/* loaded from: classes2.dex */
public final class n extends ms.j implements Function1<Pair<? extends n9.b, ? extends String>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f31757a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(j jVar) {
        super(1);
        this.f31757a = jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends n9.b, ? extends String> pair) {
        Pair<? extends n9.b, ? extends String> it = pair;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z10 = false;
        vt.a.f33658a.a("hasDefaultPaymentSetting " + ((n9.b) it.f21784a).c(), new Object[0]);
        if (((n9.b) it.f21784a).c() != null) {
            z10 = true;
        }
        this.f31757a.Q = z10;
        return Unit.f21786a;
    }
}
