package mo;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnnotationView.kt */
/* loaded from: classes2.dex */
public final class b extends hp.a<ij.y> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.b f23353d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f23354e;

    public b(@NotNull ek.b data, boolean z10) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f23353d = data;
        this.f23354e = z10;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.annotation_er;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof b)) {
            if (Intrinsics.a(this.f23353d, ((b) other).f23353d)) {
                return true;
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(ij.y yVar, int i10) {
        ij.y viewBinding = yVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f23353d);
        viewBinding.o0(Boolean.valueOf(this.f23354e));
    }
}
