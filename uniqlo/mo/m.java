package mo;

import com.uniqlo.sg.catalogue.R;
import ek.r1;
import ij.u2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImagePlusTextHorizontalSmall.kt */
/* loaded from: classes2.dex */
public final class m extends hp.a<u2> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.o f23411d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f23412e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f23413f;

    public m(@NotNull ek.o data, @NotNull OkHttpClient videoOkHttpClient) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        this.f23411d = data;
        this.f23412e = true;
        this.f23413f = videoOkHttpClient;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_featured_item_list;
    }

    @Override // hp.a
    public final void w(u2 u2Var, int i10) {
        u2 viewBinding = u2Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        ek.o oVar = this.f23411d;
        if (oVar instanceof ek.j0) {
            ek.j0 j0Var = (ek.j0) oVar;
            viewBinding.n0(j0Var);
            viewBinding.o0(this.f23412e);
            ek.o oVar2 = j0Var.f13109i;
            if (oVar2 instanceof r1) {
                ((r1) oVar2).f13202q.f12155c = false;
            }
            viewBinding.D.q(oVar2, this.f23413f);
        }
    }
}
