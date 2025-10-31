package pm;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListViewModel.kt */
/* loaded from: classes2.dex */
public final class f1<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f27618a;

    public f1(l0 l0Var) {
        this.f27618a = l0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.e
    public final void accept(Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        String str = (String) pair.f21784a;
        boolean booleanValue = ((Boolean) pair.f21785b).booleanValue();
        l0 l0Var = this.f27618a;
        l0Var.f27682y0.s(str);
        l0Var.f27684z0.s(booleanValue);
    }
}
