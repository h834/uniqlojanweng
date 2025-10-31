package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: ViewStoreDetailLoadingBindingImpl.java */
/* loaded from: classes2.dex */
public final class ay extends zx {

    /* renamed from: d0, reason: collision with root package name */
    public static final v.f f17023d0;
    public static final SparseIntArray e0;

    /* renamed from: c0, reason: collision with root package name */
    public long f17024c0;

    static {
        v.f fVar = new v.f(31);
        f17023d0 = fVar;
        fVar.a(0, new int[]{25, 26}, new int[]{R.layout.cell_store_detail_text_icon_placeholder, R.layout.cell_store_detail_text_icon_placeholder}, new String[]{"cell_store_detail_text_icon_placeholder", "cell_store_detail_text_icon_placeholder"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        e0 = sparseIntArray;
        sparseIntArray.put(R.id.border1, 27);
        sparseIntArray.put(R.id.hours_guide, 28);
        sparseIntArray.put(R.id.border2, 29);
        sparseIntArray.put(R.id.border3, 30);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ay(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r16, r16, r16, r17, r18, r19, r20, r21, r22, (ImageView) r29[4], (zf) r29[25], (zf) r29[26], (ImageView) r29[1], (ImageView) r29[3], (ImageView) r29[2]);
        Object[] b02 = h1.v.b0(fVar, view, 31, f17023d0, e0);
        ImageView imageView = (ImageView) b02[20];
        ImageView imageView2 = (ImageView) b02[22];
        ImageView imageView3 = (ImageView) b02[24];
        ImageView imageView4 = (ImageView) b02[19];
        ImageView imageView5 = (ImageView) b02[21];
        ImageView imageView6 = (ImageView) b02[23];
        ImageView imageView7 = (ImageView) b02[5];
        ImageView imageView8 = (ImageView) b02[6];
        ImageView imageView9 = (ImageView) b02[7];
        ImageView imageView10 = (ImageView) b02[8];
        ImageView imageView11 = (ImageView) b02[9];
        ImageView imageView12 = (ImageView) b02[10];
        ImageView imageView13 = (ImageView) b02[11];
        ImageView imageView14 = (ImageView) b02[12];
        ImageView imageView15 = (ImageView) b02[13];
        ImageView imageView16 = (ImageView) b02[14];
        ImageView imageView17 = (ImageView) b02[15];
        ImageView imageView18 = (ImageView) b02[16];
        ImageView imageView19 = (ImageView) b02[17];
        ImageView imageView20 = (ImageView) b02[18];
        this.f17024c0 = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        this.O.setTag(null);
        this.P.setTag(null);
        this.Q.setTag(null);
        this.R.setTag(null);
        this.S.setTag(null);
        this.T.setTag(null);
        this.U.setTag(null);
        this.V.setTag(null);
        this.W.setTag(null);
        zf zfVar = this.X;
        if (zfVar != null) {
            zfVar.f15088s = this;
        }
        ((ConstraintLayout) b02[0]).setTag(null);
        zf zfVar2 = this.Y;
        if (zfVar2 != null) {
            zfVar2.f15088s = this;
        }
        this.Z.setTag(null);
        this.f17040a0.setTag(null);
        this.f17041b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.f17024c0;
            this.f17024c0 = 0L;
        }
        if ((j10 & 4) != 0) {
            lj.b.c(this.C);
            lj.b.c(this.D);
            lj.b.c(this.E);
            lj.b.c(this.F);
            lj.b.c(this.G);
            lj.b.c(this.H);
            lj.b.c(this.I);
            lj.b.c(this.J);
            lj.b.c(this.K);
            lj.b.c(this.L);
            lj.b.c(this.M);
            lj.b.c(this.N);
            lj.b.c(this.O);
            lj.b.c(this.P);
            lj.b.c(this.Q);
            lj.b.c(this.R);
            lj.b.c(this.S);
            lj.b.c(this.T);
            lj.b.c(this.U);
            lj.b.c(this.V);
            lj.b.c(this.W);
            this.X.n0(j.a.a(this.f15082e.getContext(), R.drawable.icn_location));
            this.Y.n0(j.a.a(this.f15082e.getContext(), R.drawable.icn_call));
            lj.b.c(this.Z);
            lj.b.c(this.f17040a0);
            lj.b.c(this.f17041b0);
        }
        this.X.D();
        this.Y.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.f17024c0 != 0) {
                return true;
            }
            if (this.X.X() || this.Y.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.f17024c0 = 4L;
        }
        this.X.Z();
        this.Y.Z();
        f0();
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
                this.f17024c0 |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f17024c0 |= 1;
        }
        return true;
    }
}
