package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewMembershipPersonalizedStoreBannerBindingImpl.java */
/* loaded from: classes2.dex */
public final class vv extends uv implements c.a {
    public static final SparseIntArray H;

    @NonNull
    public final LinearLayout E;
    public final mj.c F;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.icon_personalized_store, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vv(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, H);
        this.G = -1L;
        LinearLayout linearLayout = (LinearLayout) b02[0];
        this.E = linearLayout;
        linearLayout.setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        String str;
        h1.o<String> oVar;
        String str2;
        h1.o<Boolean> oVar2;
        Boolean bool;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        gl.j jVar = this.D;
        long j11 = j10 & 15;
        String str3 = null;
        if (j11 != 0) {
            if (jVar != null) {
                oVar2 = jVar.L;
            } else {
                oVar2 = null;
            }
            k0(1, oVar2);
            if (oVar2 != null) {
                bool = oVar2.f15070b;
            } else {
                bool = null;
            }
            z10 = h1.v.i0(bool);
            if (j11 != 0) {
                j10 = z10 ? j10 | 32 : j10 | 16;
            }
        } else {
            z10 = false;
        }
        if ((32 & j10) != 0) {
            if (jVar != null) {
                oVar = jVar.M;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                str2 = oVar.f15070b;
            } else {
                str2 = null;
            }
            str = this.C.getResources().getString(R.string.text_personalization_recommendation_from_store, str2);
        } else {
            str = null;
        }
        long j12 = 15 & j10;
        if (j12 != 0) {
            if (!z10) {
                str = this.C.getResources().getString(R.string.text_personalization_frequently_visited_store_reccommend_infomation);
            }
            str3 = str;
        }
        if ((j10 & 8) != 0) {
            this.E.setOnClickListener(this.F);
        }
        if (j12 != 0) {
            i1.i.c(this.C, str3);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        gl.j jVar = this.D;
        if (jVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            jVar.f14895z.c(gl.c.PERSONALIZED_STORE_BANNER);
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
                this.G |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.G |= 1;
        }
        return true;
    }

    @Override // ij.uv
    public final void n0(gl.j jVar) {
        this.D = jVar;
        synchronized (this) {
            this.G |= 4;
        }
        o(211);
        f0();
    }
}
