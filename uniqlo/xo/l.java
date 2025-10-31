package xo;

import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.vf;
import kotlin.jvm.internal.Intrinsics;
import mp.t;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreDetailItems.kt */
/* loaded from: classes2.dex */
public final class l extends a<vf> {

    /* renamed from: f, reason: collision with root package name */
    public final String f36353f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f36354g;

    public l() {
        this(7, null, null, null);
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof l) {
            l lVar = (l) other;
            if (Intrinsics.a(lVar.f36353f, this.f36353f) && Intrinsics.a(lVar.f36354g, this.f36354g)) {
                return true;
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(v vVar, int i10) {
        vf viewBinding = (vf) vVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        String str = this.f36353f;
        if (str == null) {
            str = t.a(viewBinding, this.f36354g);
        }
        viewBinding.n0(str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l(int i10, Integer num, String str, String tag) {
        super(R.layout.cell_store_detail_text, tag);
        str = (i10 & 1) != 0 ? null : str;
        num = (i10 & 2) != 0 ? null : num;
        if ((i10 & 4) != 0) {
            tag = str + num;
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f36353f = str;
        this.f36354g = num;
    }
}
