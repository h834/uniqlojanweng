package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.uniqlo.sg.catalogue.R;
import kotlin.Unit;
import mj.c;
import vt.a;

/* compiled from: CellProductImageBindingImpl.java */
/* loaded from: classes2.dex */
public final class w9 extends v9 implements c.a {
    public static final SparseIntArray L;

    @NonNull
    public final ConstraintLayout I;
    public final mj.c J;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.product_image, 2);
        sparseIntArray.put(R.id.video_load_failed, 3);
        sparseIntArray.put(R.id.video_load_failed_image, 4);
        sparseIntArray.put(R.id.video_load_failed_text_00, 5);
        sparseIntArray.put(R.id.video_load_failed_text_01, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w9(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, L);
        ImageView imageView = (ImageView) b02[2];
        PlayerView playerView = (PlayerView) b02[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[3];
        this.K = -1L;
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[0];
        this.I = constraintLayout2;
        constraintLayout2.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.o<String> oVar;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        wl.i1 i1Var = this.F;
        long j11 = 13 & j10;
        String str = null;
        if (j11 != 0) {
            if (i1Var != null) {
                oVar = i1Var.J1;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                str = oVar.f15070b;
            }
        }
        if ((j10 & 8) != 0) {
            this.I.setOnClickListener(this.J);
        }
        if (j11 != 0 && h1.v.f15074v >= 4) {
            this.D.setContentDescription(str);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 8L;
        }
        f0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        int i11;
        boolean z11;
        Integer num = this.G;
        wl.i1 i1Var = this.F;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int intValue = num.intValue();
            h1.l lVar = i1Var.f34571k2;
            try {
                if (lVar.size() > 1) {
                    i11 = intValue - 1;
                } else {
                    i11 = intValue;
                }
                if (i11 >= 0 && i11 < lVar.size()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    if ((true ^ lVar.isEmpty()) && ((xl.l0) lVar.get(i11)).b()) {
                        i1Var.T1(i11, "Products", "Click_Video");
                    } else {
                        hj.a.b(i1Var.H, "Products", "Click_ImageZoom", null, 1 + i11, i1Var.D3, null, null, null, null, null, null, null, null, null, 130996);
                    }
                    i1Var.f34527b0.c(Integer.valueOf(intValue));
                }
            } catch (Exception e10) {
                a.C0488a c0488a = vt.a.f33658a;
                e10.printStackTrace();
                c0488a.b("ProductViewModel " + Unit.f21786a, new Object[0]);
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 1;
        }
        return true;
    }

    @Override // ij.v9
    public final void n0(Integer num) {
        this.G = num;
        synchronized (this) {
            this.K |= 2;
        }
        o(144);
        f0();
    }

    @Override // ij.v9
    public final void o0(wl.i1 i1Var) {
        this.F = i1Var;
        synchronized (this) {
            this.K |= 4;
        }
        o(207);
        f0();
    }
}
