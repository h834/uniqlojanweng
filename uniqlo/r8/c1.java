package r8;

import com.fastretailing.data.cms.entity.CmsDataType;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStylesDataManager.kt */
/* loaded from: classes.dex */
public interface c1<StyleBookProductT, StyleHintProductT, StylesHomeT> {

    /* compiled from: ProductStylesDataManager.kt */
    /* loaded from: classes.dex */
    public static final class a {
        public static /* synthetic */ wq.b a(c1 c1Var, String str, String str2, Integer num, Integer num2, String str3) {
            return c1Var.d(str, str2, num, num2, str3, 20);
        }
    }

    @NotNull
    dr.c a(int i10, @NotNull String str);

    @NotNull
    hr.f0 b(@NotNull String str);

    @NotNull
    dr.j c(String str, boolean z10, int i10, String str2, String str3, @NotNull String str4, @NotNull CmsDataType cmsDataType);

    @NotNull
    dr.c d(@NotNull String str, @NotNull String str2, Integer num, Integer num2, @NotNull String str3, int i10);

    @NotNull
    hr.f0 e(@NotNull String str);

    @NotNull
    hr.f0 f(@NotNull String str);

    @NotNull
    dr.c g(@NotNull String str, @NotNull String str2, Integer num, Integer num2, String str3, String str4, @NotNull String str5, int i10);

    @NotNull
    hr.f0 h(@NotNull String str);

    @NotNull
    dr.c i(@NotNull String str, @NotNull String str2, Integer num, Integer num2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i10, boolean z10);

    @NotNull
    dr.c j(@NotNull String str, @NotNull String str2, Integer num, Integer num2, @NotNull String str3, int i10);

    @NotNull
    dr.c k(int i10, @NotNull String str, boolean z10);

    @NotNull
    hr.a0 l();

    @NotNull
    hr.f0 m(@NotNull String str);
}
