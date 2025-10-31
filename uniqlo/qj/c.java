package qj;

import an.o1;
import android.app.Activity;
import android.content.Intent;
import com.uniqlo.ja.catalogue.optout.view.mobile.withdrawn.WithdrawnActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;

/* compiled from: WithdrawalFragment.kt */
/* loaded from: classes2.dex */
public final class c extends j implements Function1<o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28503a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar) {
        super(1);
        this.f28503a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(o1 o1Var) {
        a aVar = this.f28503a;
        hj.a aVar2 = aVar.f28496h0;
        if (aVar2 != null) {
            hj.a.b(aVar2, "Membership", "Click", "Withdrawal", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
            fn.a aVar3 = aVar.f28495f0;
            if (aVar3 != null) {
                int i10 = WithdrawnActivity.f10661d;
                Activity context = aVar3.f14016a;
                Intrinsics.checkNotNullParameter(context, "context");
                context.startActivity(new Intent(context, (Class<?>) WithdrawnActivity.class));
                aVar.f0().finish();
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
        Intrinsics.k("analyticsManager");
        throw null;
    }
}
