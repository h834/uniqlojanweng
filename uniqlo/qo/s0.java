package qo;

import android.widget.TextView;
import ij.e3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterItemCell.kt */
/* loaded from: classes2.dex */
public final class s0 extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f28747a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e3 f28748b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(k0 k0Var, e3 e3Var) {
        super(1);
        this.f28747a = k0Var;
        this.f28748b = e3Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        Boolean bool2 = bool;
        Intrinsics.c(bool2);
        if (bool2.booleanValue()) {
            k0 k0Var = this.f28747a;
            k0Var.getClass();
            TextView textView = this.f28748b.C;
            zl.m1 m1Var = k0Var.f28703e;
            m1Var.getClass();
            if (!(textView instanceof TextView)) {
                textView = null;
            }
            if (textView != null) {
                m1Var.f38779r0.c(textView);
            }
        }
        return Unit.f21786a;
    }
}
