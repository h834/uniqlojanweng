package xo;

import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.xf;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import mp.t;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreDetailItems.kt */
/* loaded from: classes2.dex */
public final class k extends a<xf> {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f36348k = 0;

    /* renamed from: f, reason: collision with root package name */
    public final Function0<Unit> f36349f;

    /* renamed from: g, reason: collision with root package name */
    public final String f36350g;
    public final Integer h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f36351i;

    /* renamed from: j, reason: collision with root package name */
    public final Integer f36352j;

    public k() {
        this((e) null, (String) null, (Integer) null, (Integer) null, (String) null, 63);
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof k) {
            k kVar = (k) other;
            if (Intrinsics.a(kVar.f36350g, this.f36350g) && Intrinsics.a(kVar.h, this.h) && Intrinsics.a(kVar.f36351i, this.f36351i)) {
                return true;
            }
        }
        return false;
    }

    @Override // hp.a
    public final void w(v vVar, int i10) {
        boolean z10;
        xf viewBinding = (xf) vVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        String str = this.f36350g;
        if (str != null && !kotlin.text.n.k(str)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            str = t.a(viewBinding, this.f36351i);
        }
        viewBinding.o0(str);
        viewBinding.n0(t.a(viewBinding, this.f36352j));
        viewBinding.p0(this.h);
        viewBinding.q0(new androidx.activity.e(this, 20));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ k(e eVar, String str, Integer num, Integer num2, String str2, int i10) {
        this(r3, r4, r5, r6, (Integer) null, str2);
        e eVar2 = (i10 & 1) != 0 ? null : eVar;
        String str3 = (i10 & 2) != 0 ? null : str;
        Integer num3 = (i10 & 4) != 0 ? null : num;
        Integer valueOf = (i10 & 8) != 0 ? Integer.valueOf(R.string.text_unavailable) : num2;
        if ((i10 & 32) != 0) {
            str2 = str3 + num3 + valueOf;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Function0<Unit> function0, String str, Integer num, Integer num2, Integer num3, @NotNull String tag) {
        super(R.layout.cell_store_detail_text_icon, tag);
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f36349f = function0;
        this.f36350g = str;
        this.h = num;
        this.f36351i = num2;
        this.f36352j = num3;
    }
}
