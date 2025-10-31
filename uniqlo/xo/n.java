package xo;

import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.dg;
import kotlin.jvm.internal.Intrinsics;
import mp.t;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreDetailItems.kt */
/* loaded from: classes2.dex */
public final class n extends a<dg> {

    /* renamed from: f, reason: collision with root package name */
    public final String f36357f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f36358g;

    public n() {
        this(7, null, null);
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof n) {
            n nVar = (n) other;
            if (Intrinsics.a(nVar.f36357f, this.f36357f) && Intrinsics.a(nVar.f36358g, this.f36358g)) {
                return true;
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(v vVar, int i10) {
        dg viewBinding = (dg) vVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        String a10 = t.a(viewBinding, this.f36358g);
        if (a10 == null) {
            a10 = this.f36357f;
        }
        viewBinding.n0(a10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n(int i10, Integer num, String tag) {
        super(R.layout.cell_store_detail_title, tag);
        num = (i10 & 2) != 0 ? null : num;
        if ((i10 & 4) != 0) {
            tag = ((String) null) + num;
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f36357f = null;
        this.f36358g = num;
    }
}
