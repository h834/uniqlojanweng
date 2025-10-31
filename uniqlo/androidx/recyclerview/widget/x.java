package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.a;

/* compiled from: PagerSnapHelper.java */
/* loaded from: classes.dex */
public class x extends d0 {

    /* renamed from: c, reason: collision with root package name */
    public v f5832c;

    /* renamed from: d, reason: collision with root package name */
    public u f5833d;

    /* compiled from: PagerSnapHelper.java */
    /* loaded from: classes.dex */
    public class a extends r {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.r, androidx.recyclerview.widget.RecyclerView.z
        public final void c(View view, RecyclerView.z.a aVar) {
            x xVar = x.this;
            int[] b9 = xVar.b(xVar.f5676a.getLayoutManager(), view);
            int i10 = b9[0];
            int i11 = b9[1];
            int i12 = i(Math.max(Math.abs(i10), Math.abs(i11)));
            if (i12 > 0) {
                DecelerateInterpolator decelerateInterpolator = this.f5821j;
                aVar.f5608a = i10;
                aVar.f5609b = i11;
                aVar.f5610c = i12;
                aVar.f5612e = decelerateInterpolator;
                aVar.f5613f = true;
            }
        }

        @Override // androidx.recyclerview.widget.r
        public final float h(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.r
        public final int j(int i10) {
            return Math.min(100, super.j(i10));
        }
    }

    public static int g(@NonNull View view, w wVar) {
        return ((wVar.c(view) / 2) + wVar.e(view)) - ((wVar.l() / 2) + wVar.k());
    }

    public static View h(RecyclerView.n nVar, w wVar) {
        int H = nVar.H();
        View view = null;
        if (H == 0) {
            return null;
        }
        int l10 = (wVar.l() / 2) + wVar.k();
        int i10 = a.e.API_PRIORITY_OTHER;
        for (int i11 = 0; i11 < H; i11++) {
            View G = nVar.G(i11);
            int abs = Math.abs(((wVar.c(G) / 2) + wVar.e(G)) - l10);
            if (abs < i10) {
                view = G;
                i10 = abs;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.d0
    public final int[] b(@NonNull RecyclerView.n nVar, @NonNull View view) {
        int[] iArr = new int[2];
        if (nVar.o()) {
            iArr[0] = g(view, i(nVar));
        } else {
            iArr[0] = 0;
        }
        if (nVar.p()) {
            iArr[1] = g(view, j(nVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.d0
    public final RecyclerView.z c(@NonNull RecyclerView.n nVar) {
        if (!(nVar instanceof RecyclerView.z.b)) {
            return null;
        }
        return new a(this.f5676a.getContext());
    }

    @Override // androidx.recyclerview.widget.d0
    public View d(RecyclerView.n nVar) {
        if (nVar.p()) {
            return h(nVar, j(nVar));
        }
        if (nVar.o()) {
            return h(nVar, i(nVar));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.d0
    public final int e(RecyclerView.n nVar, int i10, int i11) {
        w wVar;
        boolean z10;
        PointF b9;
        int L = nVar.L();
        if (L == 0) {
            return -1;
        }
        View view = null;
        if (nVar.p()) {
            wVar = j(nVar);
        } else if (nVar.o()) {
            wVar = i(nVar);
        } else {
            wVar = null;
        }
        if (wVar == null) {
            return -1;
        }
        int H = nVar.H();
        boolean z11 = false;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i14 = 0; i14 < H; i14++) {
            View G = nVar.G(i14);
            if (G != null) {
                int g4 = g(G, wVar);
                if (g4 <= 0 && g4 > i13) {
                    view2 = G;
                    i13 = g4;
                }
                if (g4 >= 0 && g4 < i12) {
                    view = G;
                    i12 = g4;
                }
            }
        }
        int i15 = 1;
        if (!nVar.o() ? i11 > 0 : i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && view != null) {
            return RecyclerView.n.O(view);
        }
        if (!z10 && view2 != null) {
            return RecyclerView.n.O(view2);
        }
        if (z10) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int O = RecyclerView.n.O(view);
        int L2 = nVar.L();
        if ((nVar instanceof RecyclerView.z.b) && (b9 = ((RecyclerView.z.b) nVar).b(L2 - 1)) != null && (b9.x < 0.0f || b9.y < 0.0f)) {
            z11 = true;
        }
        if (z11 == z10) {
            i15 = -1;
        }
        int i16 = O + i15;
        if (i16 < 0 || i16 >= L) {
            return -1;
        }
        return i16;
    }

    @NonNull
    public final w i(@NonNull RecyclerView.n nVar) {
        u uVar = this.f5833d;
        if (uVar == null || uVar.f5829a != nVar) {
            this.f5833d = new u(nVar);
        }
        return this.f5833d;
    }

    @NonNull
    public final w j(@NonNull RecyclerView.n nVar) {
        v vVar = this.f5832c;
        if (vVar == null || vVar.f5829a != nVar) {
            this.f5832c = new v(nVar);
        }
        return this.f5832c;
    }
}
