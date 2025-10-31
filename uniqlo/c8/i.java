package c8;

import com.fastretailing.data.collection.entity.BackInStock;
import hr.f0;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import w7.v;

/* compiled from: FavoritesDataManager.kt */
/* loaded from: classes.dex */
public interface i<PRODUCT_COLLECTION, FAVORITE_ALL> {

    /* compiled from: FavoritesDataManager.kt */
    /* loaded from: classes.dex */
    public static final class a {
        public static /* synthetic */ wq.b a(i iVar, int i10, int i11, boolean z10, String str, int i12) {
            int i13;
            boolean z11;
            boolean z12;
            if ((i12 & 1) != 0) {
                i10 = 20;
            }
            int i14 = i10;
            if ((i12 & 2) != 0) {
                i13 = 0;
            } else {
                i13 = i11;
            }
            if ((i12 & 4) != 0) {
                z11 = false;
            } else {
                z11 = z10;
            }
            if ((i12 & 8) != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if ((i12 & 16) != 0) {
                w7.v.Companion.getClass();
                str = v.a.b();
            }
            return iVar.a0(i14, i13, str, z11, z12);
        }
    }

    @NotNull
    wq.b Y();

    @NotNull
    wq.b Z(@NotNull List<d0> list, boolean z10);

    @NotNull
    dr.r a0(int i10, int i11, @NotNull String str, boolean z10, boolean z11);

    @NotNull
    wq.b b0();

    @NotNull
    wq.b c0(String str, String str2, String str3, String str4, String str5, Boolean bool);

    @NotNull
    dr.r d0(@NotNull BackInStock backInStock, boolean z10);

    @NotNull
    wq.j<FAVORITE_ALL> e0();

    @NotNull
    f0 f0();

    @NotNull
    wq.b g0(String str, String str2, String str3, String str4, String str5);
}
