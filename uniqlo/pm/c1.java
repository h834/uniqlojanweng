package pm;

import android.os.Handler;
import android.os.Looper;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListViewModel.kt */
/* loaded from: classes2.dex */
public final class c1 extends ms.j implements Function1<Pair<? extends Double, ? extends Double>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f27605a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(l0 l0Var) {
        super(1);
        this.f27605a = l0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends Double, ? extends Double> pair) {
        B b9;
        Pair<? extends Double, ? extends Double> it = pair;
        Intrinsics.checkNotNullParameter(it, "it");
        A a10 = it.f21784a;
        l0 l0Var = this.f27605a;
        if (a10 == 0) {
            new Handler(Looper.getMainLooper()).postDelayed(new androidx.activity.l(l0Var, 23), 10000L);
        } else {
            b1 block = new b1(l0Var);
            Intrinsics.checkNotNullParameter(it, "<this>");
            Intrinsics.checkNotNullParameter(block, "block");
            A a11 = it.f21784a;
            if (a11 != 0 && (b9 = it.f21785b) != 0) {
                block.invoke(new Pair<>(a11, b9));
            }
        }
        return Unit.f21786a;
    }
}
