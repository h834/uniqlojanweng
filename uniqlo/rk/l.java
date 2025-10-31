package rk;

import com.fastretailing.data.cms.entity.CmsDataType;
import com.fastretailing.data.preferences.entity.VideoSetting;
import java.util.List;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeUseCase.kt */
/* loaded from: classes2.dex */
public interface l extends gk.d0 {
    @NotNull
    wq.p<Boolean> A();

    void B(int i10);

    void B2();

    void I(Integer num, @NotNull List list);

    @NotNull
    ir.r K();

    @NotNull
    wq.j<List<String>> L();

    @NotNull
    hr.f0 S0();

    @NotNull
    wq.j<sk.v> S4();

    @NotNull
    wq.j<Pair<List<String>, Boolean>> W1();

    void Y();

    @NotNull
    wq.j<Integer> b();

    @NotNull
    wq.j<em.j> b0();

    void b5(String str, boolean z10, int i10, String str2, String str3, @NotNull String str4, @NotNull CmsDataType cmsDataType);

    @NotNull
    hr.a0 c1();

    @NotNull
    wq.p<em.a> c3();

    void c5();

    @NotNull
    String d();

    @NotNull
    wq.b f(@NotNull String str, @NotNull String str2);

    @NotNull
    ir.n f4();

    void g(int i10);

    @NotNull
    hr.f0 g4();

    @NotNull
    hr.a0 h4();

    @NotNull
    wq.j<VideoSetting> i();

    void i4();

    @NotNull
    wq.b j0();

    @NotNull
    wq.j<Pair<List<String>, sk.w>> o4();

    @NotNull
    dr.p t2();

    @NotNull
    wq.p<Integer> u();

    void w2(@NotNull String str, boolean z10, boolean z11, Boolean bool, @NotNull String str2, Boolean bool2, Boolean bool3);

    void w5(w wVar);

    void x2();

    void z1();
}
