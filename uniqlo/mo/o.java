package mo;

import com.uniqlo.sg.catalogue.R;
import ek.r1;
import ek.v0;
import ij.c1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImagePlusTextNavigationItem.kt */
/* loaded from: classes2.dex */
public final class o extends hp.a<c1> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.o f23417d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f23418e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f23419f;

    public o(@NotNull ek.o data, @NotNull OkHttpClient videoOkHttpClient) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        this.f23417d = data;
        this.f23418e = true;
        this.f23419f = videoOkHttpClient;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_category_image_plus_text;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof o)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(c1 c1Var, int i10) {
        String str;
        c1 viewBinding = c1Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        ek.o oVar = this.f23417d;
        if (oVar instanceof ek.j0) {
            ek.j0 j0Var = (ek.j0) oVar;
            viewBinding.r0(j0Var);
            v0 v0Var = j0Var.f13106d;
            if (v0Var != null) {
                str = v0Var.f13244c;
            } else {
                str = null;
            }
            viewBinding.o0(str);
            viewBinding.q0(Boolean.valueOf(this.f23418e));
            viewBinding.p0(Boolean.FALSE);
            ek.o oVar2 = j0Var.f13109i;
            if (oVar2 instanceof r1) {
                ((r1) oVar2).f13202q.f12155c = false;
            }
            viewBinding.G.q(oVar2, this.f23419f);
        }
    }
}
