package fo;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class p0 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14202a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f14203b;

    public /* synthetic */ p0(t0 t0Var, int i10) {
        this.f14202a = i10;
        this.f14203b = t0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f14202a;
        t0 this$0 = this.f14203b;
        switch (i10) {
            case 0:
                int i11 = t0.f14230b1;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                wl.i1 i1Var = this$0.A0;
                if (i1Var != null) {
                    i1Var.f34568j4.s(false);
                    i1Var.f34636y.O();
                    this$0.V0.getValue().j();
                    return;
                }
                Intrinsics.k("productViewModel");
                throw null;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                wl.i1 i1Var2 = this$0.A0;
                if (i1Var2 != null) {
                    i1Var2.N1(i1Var2.M2);
                    return;
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
        }
    }
}
