package mo;

import com.uniqlo.sg.catalogue.R;
import ek.r1;
import ij.z5;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImagePlusTextLineupItem.kt */
/* loaded from: classes2.dex */
public final class n extends hp.a<z5> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.o f23414d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f23415e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f23416f;

    public n(@NotNull ek.o data, @NotNull OkHttpClient videoOkHttpClient) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        this.f23414d = data;
        this.f23415e = true;
        this.f23416f = videoOkHttpClient;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_image_plus_text_line_up;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof n) {
            if (Intrinsics.a(this.f23414d, ((n) other).f23414d)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof n;
    }

    @Override // hp.a
    public final void w(z5 z5Var, int i10) {
        z5 viewBinding = z5Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        ek.o oVar = this.f23414d;
        if (oVar instanceof ek.j0) {
            ek.j0 j0Var = (ek.j0) oVar;
            viewBinding.E.setText(j0Var.f13103a);
            viewBinding.n0(Boolean.valueOf(this.f23415e));
            ek.o oVar2 = j0Var.f13109i;
            if (oVar2 instanceof r1) {
                ((r1) oVar2).f13202q.f12155c = false;
            }
            viewBinding.D.q(oVar2, this.f23416f);
        }
    }
}
