package r8;

import com.fastretailing.data.common.entity.SPAResponseT;
import java.util.List;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import w7.v;

/* compiled from: ProductDataManager.kt */
/* loaded from: classes.dex */
public interface a<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeyWordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> {

    /* compiled from: ProductDataManager.kt */
    /* renamed from: r8.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0406a {
        public static /* synthetic */ wq.b a(a aVar, String str, String str2, int i10) {
            boolean z10;
            if ((i10 & 2) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                w7.v.Companion.getClass();
                str2 = v.a.b();
            }
            return aVar.H(str, str2, z10);
        }

        public static /* synthetic */ wq.b b(a aVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, boolean z10, boolean z11, boolean z12, Boolean bool, String str9, Boolean bool2, String str10, Boolean bool3, int i10) {
            boolean z13;
            boolean z14;
            boolean z15;
            String str11;
            if ((i10 & 512) != 0) {
                z13 = false;
            } else {
                z13 = z10;
            }
            if ((i10 & 1024) != 0) {
                z14 = false;
            } else {
                z14 = z11;
            }
            if ((i10 & 2048) != 0) {
                z15 = false;
            } else {
                z15 = z12;
            }
            if ((i10 & 32768) != 0) {
                w7.v.Companion.getClass();
                str11 = v.a.b();
            } else {
                str11 = str10;
            }
            return aVar.e(str, str2, str3, str4, str5, str6, str7, str8, num, z13, z14, z15, bool, str9, bool2, str11, bool3);
        }
    }

    @NotNull
    wq.p<SPAResponseT<com.fastretailing.data.product.entity.local.o>> A();

    @NotNull
    dr.h B(int i10);

    @NotNull
    wq.b C();

    @NotNull
    ir.k D();

    @NotNull
    hr.f0 E(@NotNull String str, String str2);

    @NotNull
    wq.b F(@NotNull String str, String str2, @NotNull String str3, boolean z10);

    @NotNull
    hr.a0 G();

    @NotNull
    dr.r H(@NotNull String str, @NotNull String str2, boolean z10);

    @NotNull
    wq.b I(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z10);

    @NotNull
    wq.b J(Boolean bool, boolean z10);

    @NotNull
    wq.b K(@NotNull String str);

    @NotNull
    wq.j<PDPBannerT> L(@NotNull String str);

    @NotNull
    tr.d a(String str);

    @NotNull
    hr.k b();

    @NotNull
    wq.b c();

    @NotNull
    wq.b d(@NotNull String str, @NotNull String str2, @NotNull String str3, Boolean bool, @NotNull String str4, @NotNull String str5, Boolean bool2, Boolean bool3);

    @NotNull
    wq.b e(@NotNull String str, @NotNull String str2, @NotNull String str3, String str4, @NotNull String str5, String str6, String str7, String str8, Integer num, boolean z10, boolean z11, boolean z12, Boolean bool, @NotNull String str9, Boolean bool2, @NotNull String str10, Boolean bool3);

    @NotNull
    dr.j f();

    @NotNull
    dr.h g(int i10);

    @NotNull
    wq.j<Integer> g0();

    @NotNull
    hr.a0 h(@NotNull String str);

    @NotNull
    wq.j<Boolean> i();

    @NotNull
    Pair<Boolean, Integer> j(@NotNull List<Pair<Integer, String>> list, @NotNull List<String> list2);

    @NotNull
    tr.d k(@NotNull String str);

    @NotNull
    wq.j<StoreModeProductT> l();

    @NotNull
    wq.b m(@NotNull String str, boolean z10);

    @NotNull
    hr.a0 n();

    @NotNull
    wq.j<NextModelT> o(@NotNull String str);

    @NotNull
    hr.a0 p();

    @NotNull
    hr.a0 q();

    @NotNull
    wq.j<List<StoreModeProductT>> r();

    @NotNull
    hr.a0 s();

    @NotNull
    hr.f0 t(@NotNull String str, String str2);

    @NotNull
    ir.m u();

    @NotNull
    hr.f0 v(@NotNull String str, String str2);

    @NotNull
    ir.k w(Integer num, Integer num2, Integer num3);

    @NotNull
    wq.p<KeyWordSuggestionT> x(@NotNull String str, int i10, int i11, int i12);

    @NotNull
    wq.b y(@NotNull String str, @NotNull String str2, @NotNull String str3);

    @NotNull
    dr.q z();
}
