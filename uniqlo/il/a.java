package il;

import gk.d0;
import ir.r;
import org.jetbrains.annotations.NotNull;
import wq.j;

/* compiled from: MembershipUseCase.kt */
/* loaded from: classes2.dex */
public interface a extends d0 {

    /* compiled from: MembershipUseCase.kt */
    /* renamed from: il.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0237a {
        public static /* synthetic */ void a(a aVar, boolean z10, boolean z11, boolean z12, int i10) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            if ((i10 & 2) != 0) {
                z11 = false;
            }
            if ((i10 & 4) != 0) {
                z12 = false;
            }
            aVar.H(z10, z11, z12);
        }
    }

    @NotNull
    sj.b G0();

    void H(boolean z10, boolean z11, boolean z12);

    @NotNull
    r K();

    void U0();

    @NotNull
    j<Boolean> c();

    @NotNull
    j<tj.a> j();

    @NotNull
    j<Boolean> m();
}
