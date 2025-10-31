package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.cmsER.VideoImageERWidget;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellImagePlusTextLineUpBindingImpl.java */
/* loaded from: classes2.dex */
public final class a6 extends z5 implements c.a {
    public static final SparseIntArray I;
    public final mj.c G;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.image_video_widget, 1);
        sparseIntArray.put(R.id.title, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a6(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ConstraintLayout) r0[0], (VideoImageERWidget) r0[1], (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, I);
        this.H = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        Resources resources;
        int i10;
        long j11;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        Boolean bool = this.F;
        long j12 = j10 & 12;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j12 != 0) {
                if (i02) {
                    j11 = 32;
                } else {
                    j11 = 16;
                }
                j10 |= j11;
            }
            if (i02) {
                resources = this.C.getResources();
                i10 = R.dimen.xm_spacing;
            } else {
                resources = this.C.getResources();
                i10 = R.dimen.no_spacer;
            }
            f10 = resources.getDimension(i10);
        } else {
            f10 = 0.0f;
        }
        if ((8 & j10) != 0) {
            this.C.setOnClickListener(this.G);
        }
        if ((j10 & 12) != 0) {
            lj.b.q(this.C, f10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 8L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.z5
    public final void n0(Boolean bool) {
        this.F = bool;
        synchronized (this) {
            this.H |= 4;
        }
        o(90);
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
    }
}
