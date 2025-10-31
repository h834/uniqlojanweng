package q8;

import org.jetbrains.annotations.NotNull;

/* compiled from: AccountPreferencesDataManager.kt */
/* loaded from: classes.dex */
public interface b {

    /* compiled from: AccountPreferencesDataManager.kt */
    /* loaded from: classes.dex */
    public static final class a {
        public static /* synthetic */ wq.b a(b bVar, boolean z10, int i10) {
            boolean z11;
            if ((i10 & 1) != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return bVar.w(z11, z10);
        }
    }

    @NotNull
    dr.h A();

    @NotNull
    dr.h a();

    @NotNull
    dr.h b();

    @NotNull
    hr.g c();

    @NotNull
    dr.h d();

    @NotNull
    ir.k e();

    @NotNull
    ir.k f();

    @NotNull
    dr.h g(@NotNull String str);

    @NotNull
    dr.h h(@NotNull String str);

    @NotNull
    dr.h i(@NotNull String str);

    @NotNull
    ir.k j();

    @NotNull
    ir.k k();

    @NotNull
    dr.h l(boolean z10);

    @NotNull
    hr.z m();

    @NotNull
    dr.i n();

    @NotNull
    dr.h o(@NotNull String str);

    void p(boolean z10);

    @NotNull
    dr.h q(String str);

    @NotNull
    dr.h r(boolean z10);

    @NotNull
    dr.i s();

    @NotNull
    dr.h t(int i10);

    @NotNull
    hr.a0 u();

    @NotNull
    dr.h v();

    @NotNull
    dr.h w(boolean z10, boolean z11);

    @NotNull
    dr.i x();

    @NotNull
    dr.h y();

    @NotNull
    dr.h z();
}
