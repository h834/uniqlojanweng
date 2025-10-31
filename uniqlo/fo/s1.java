package fo;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: ProductImagePagerAdapter.kt */
/* loaded from: classes2.dex */
public final class s1 extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v1 f14222a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f14223b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(v1 v1Var, int i10) {
        super(1);
        this.f14222a = v1Var;
        this.f14223b = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0024, code lost:
    
        if (r2 != false) goto L10;
     */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Unit invoke(Boolean bool) {
        boolean z10;
        bool.booleanValue();
        v1 v1Var = this.f14222a;
        ArrayList arrayList = v1Var.f14367g;
        int i10 = this.f14223b;
        xl.l0 l0Var = (xl.l0) zr.z.w(i10, arrayList);
        boolean z11 = true;
        if (v1Var.f14364d.m4) {
            if (l0Var != null && !l0Var.b()) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        v1Var.q(i10);
        if (l0Var == null || !l0Var.f35970e) {
            z11 = false;
        }
        if (z11) {
            v1Var.f14366f.invoke();
        }
        return Unit.f21786a;
    }
}
