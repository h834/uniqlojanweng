package l7;

import com.fastretailing.data.uqpay.entity.PayInformation;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountDataManager.kt */
/* loaded from: classes.dex */
public interface a<ACCOUNT, LINKAGE> {

    /* compiled from: AccountDataManager.kt */
    /* renamed from: l7.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0288a {
        public static /* synthetic */ wq.b a(a aVar, boolean z10, boolean z11, boolean z12, boolean z13, int i10) {
            if ((i10 & 1) != 0) {
                z10 = true;
            }
            if ((i10 & 2) != 0) {
                z11 = false;
            }
            if ((i10 & 4) != 0) {
                z12 = false;
            }
            if ((i10 & 8) != 0) {
                z13 = false;
            }
            return aVar.d(z10, z11, z12, z13);
        }

        public static /* synthetic */ wq.b b(a aVar, boolean z10, int i10) {
            boolean z11;
            if ((i10 & 1) != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return aVar.a(z11, z10);
        }
    }

    @NotNull
    hr.a0 E();

    @NotNull
    dr.r a(boolean z10, boolean z11);

    @NotNull
    ir.s b(@NotNull String str, @NotNull String str2, String str3, String str4, boolean z10, Boolean bool, boolean z11);

    @NotNull
    dr.r c(@NotNull String str, @NotNull String str2, boolean z10, boolean z11, boolean z12, PayInformation payInformation);

    @NotNull
    ir.i d(boolean z10, boolean z11, boolean z12, boolean z13);

    @NotNull
    hr.f0 j();
}
