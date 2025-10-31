package qj;

import an.o1;
import com.uniqlo.sg.catalogue.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;

/* compiled from: WithdrawalFragment.kt */
/* loaded from: classes2.dex */
public final class b extends j implements Function1<o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28502a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar) {
        super(1);
        this.f28502a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(o1 o1Var) {
        fn.a aVar = this.f28502a.f28495f0;
        if (aVar != null) {
            fn.a.S(aVar, aVar.f14020e.t(), aVar.f14016a.getString(R.string.text_app_terms_of_use), null, null, null, 124);
            return Unit.f21786a;
        }
        Intrinsics.k("navigator");
        throw null;
    }
}
