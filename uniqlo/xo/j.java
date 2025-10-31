package xo;

import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.tf;
import kotlin.jvm.internal.Intrinsics;
import mp.t;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreDetailItems.kt */
/* loaded from: classes2.dex */
public final class j extends a<tf> {

    /* renamed from: f, reason: collision with root package name */
    public final String f36346f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f36347g;

    public j() {
        this(7, null, null);
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof j) {
            j jVar = (j) other;
            if (Intrinsics.a(jVar.f36346f, this.f36346f) && Intrinsics.a(jVar.f36347g, this.f36347g)) {
                return true;
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(v vVar, int i10) {
        tf viewBinding = (tf) vVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        String a10 = t.a(viewBinding, this.f36347g);
        if (a10 == null) {
            a10 = this.f36346f;
        }
        viewBinding.n0(a10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j(int i10, Integer num, String tag) {
        super(R.layout.cell_store_detail_subtitle, tag);
        num = (i10 & 2) != 0 ? null : num;
        if ((i10 & 4) != 0) {
            tag = ((String) null) + num;
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f36346f = null;
        this.f36347g = num;
    }
}
