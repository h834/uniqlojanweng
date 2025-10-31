package zl;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductCatalogL3ListViewModel.kt */
/* loaded from: classes2.dex */
public final class b0 extends ms.j implements Function1<Pair<? extends g3, ? extends String>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f38527a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(y yVar) {
        super(1);
        this.f38527a = yVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends g3, ? extends String> pair) {
        Pair<? extends g3, ? extends String> pair2 = pair;
        Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
        g3 g3Var = (g3) pair2.f21784a;
        String str = (String) pair2.f21785b;
        y yVar = this.f38527a;
        if (g3Var != null) {
            yVar.f39017r.c(g3Var);
        } else if (str != null) {
            yVar.f39018s.c(str);
        }
        return Unit.f21786a;
    }
}
