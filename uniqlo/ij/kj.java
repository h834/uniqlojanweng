package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import kotlin.jvm.internal.Intrinsics;
import mj.c;
import rj.a;

/* compiled from: DialogFavoriteSelectionBindingImpl.java */
/* loaded from: classes2.dex */
public final class kj extends jj implements c.a {
    public static final v.f M;
    public static final SparseIntArray N;
    public final mj.c K;
    public long L;

    static {
        v.f fVar = new v.f(8);
        M = fVar;
        fVar.a(1, new int[]{3}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.title, 4);
        sparseIntArray.put(R.id.favorite_color_list, 5);
        sparseIntArray.put(R.id.bottomView, 6);
        sparseIntArray.put(R.id.snackbarView, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kj(@NonNull View view, h1.f fVar) {
        super(fVar, view, r5, r6, r7, r8, r9, r10);
        Object[] b02 = h1.v.b0(fVar, view, 8, M, N);
        ow owVar = (ow) b02[3];
        Button button = (Button) b02[2];
        RecyclerView recyclerView = (RecyclerView) b02[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[1];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) b02[7];
        this.L = -1L;
        ow owVar2 = this.C;
        if (owVar2 != null) {
            owVar2.f15088s = this;
        }
        this.D.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        a.b bVar;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        pk.k kVar = this.I;
        long j11 = 14 & j10;
        if (j11 != 0) {
            if (kVar != null) {
                bVar = kVar.f29714f;
            } else {
                bVar = null;
            }
            k0(1, bVar);
            if (bVar != null) {
                z10 = bVar.f15069b;
                if (j11 != 0) {
                    this.C.n0(Boolean.valueOf(z10));
                }
                if ((j10 & 8) != 0) {
                    this.D.setOnClickListener(this.K);
                }
                this.C.D();
            }
        }
        z10 = false;
        if (j11 != 0) {
        }
        if ((j10 & 8) != 0) {
        }
        this.C.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            if (this.C.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 8L;
        }
        this.C.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        pk.k kVar = this.I;
        if (kVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            pk.d dVar = kVar.f27566p;
            dVar.r5();
            hr.h0 r10 = dVar.r3().x(kVar.f27569s).r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, null, null, new pk.j(kVar), 3), kVar.f29715i);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    @Override // ij.jj
    public final void n0(pk.k kVar) {
        this.I = kVar;
        synchronized (this) {
            this.L |= 4;
        }
        o(207);
        f0();
    }
}
