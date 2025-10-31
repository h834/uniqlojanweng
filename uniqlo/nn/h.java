package nn;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import gp.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.o;

/* compiled from: CouponListHelper.kt */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f24571a;

    /* renamed from: b, reason: collision with root package name */
    public Resources f24572b;

    /* renamed from: c, reason: collision with root package name */
    public l f24573c;

    /* renamed from: d, reason: collision with root package name */
    public l f24574d;

    /* renamed from: e, reason: collision with root package name */
    public l f24575e;

    /* renamed from: f, reason: collision with root package name */
    public l f24576f;

    /* renamed from: g, reason: collision with root package name */
    public l f24577g;

    @NotNull
    public final b0 h;

    /* renamed from: i, reason: collision with root package name */
    public jk.c f24578i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final androidx.constraintlayout.widget.c f24579j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final androidx.constraintlayout.widget.c f24580k;

    /* compiled from: CouponListHelper.kt */
    /* loaded from: classes2.dex */
    public static final class a extends RecyclerView.m {

        /* renamed from: a, reason: collision with root package name */
        public final int f24581a;

        public a(int i10) {
            this.f24581a = i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void d(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.a0 state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            parent.getClass();
            int K = RecyclerView.K(view);
            int i10 = this.f24581a;
            if (K == 0) {
                outRect.top = i10;
            }
            int K2 = RecyclerView.K(view);
            Intrinsics.checkNotNullParameter(parent, "<this>");
            RecyclerView.f adapter = parent.getAdapter();
            if (adapter != null) {
                Intrinsics.checkNotNullExpressionValue(adapter, "requireNotNull(...)");
                if (K2 == adapter.m() - 1) {
                    outRect.bottom = i10;
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("RV.adapter should not be null here!".toString());
        }
    }

    public h() {
        gp.e<gp.h> eVar = new gp.e<>();
        eVar.B();
        this.f24571a = eVar;
        this.h = b0.f39229a;
        this.f24579j = new androidx.constraintlayout.widget.c();
        this.f24580k = new androidx.constraintlayout.widget.c();
    }

    public static l a(String str) {
        l lVar = new l();
        if (!lVar.f14975f) {
            lVar.f14975f = true;
            lVar.x();
        }
        lVar.C(new e(str, 0, ""));
        return lVar;
    }

    public static void b(l lVar) {
        lVar.D(o.b(new d9.b(R.layout.cell_coupon_empty, 1)), true);
    }
}
