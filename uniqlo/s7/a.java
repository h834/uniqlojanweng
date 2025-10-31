package s7;

import hr.a0;
import java.util.List;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsDataManager.kt */
/* loaded from: classes.dex */
public interface a<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> {
    @NotNull
    wq.b A0();

    @NotNull
    wq.b B0(boolean z10);

    @NotNull
    wq.b C0(boolean z10);

    @NotNull
    wq.b D0(@NotNull String str);

    @NotNull
    a0 E0();

    @NotNull
    wq.j<Pair<List<String>, LIST_BUSINESS_MODEL>> F0();

    @NotNull
    hr.g G0();

    @NotNull
    wq.j<List<String>> L();

    @NotNull
    wq.j<TICKER_BUSINESS_MODEL> S();

    @NotNull
    wq.b c0();

    @NotNull
    wq.j<String> h0();

    @NotNull
    dr.h j0();

    void n0(@NotNull String str);

    @NotNull
    wq.j<Pair<String, CATEGORY_BUSINESS_MODEL>> q0(@NotNull String str);

    @NotNull
    wq.j<BANNER_BUSINESS_MODEL> t0();

    @NotNull
    wq.j<PDP_CMS_BUSINESS_MODEL> x0();

    void y0(@NotNull List<String> list);

    @NotNull
    wq.b z0();
}
