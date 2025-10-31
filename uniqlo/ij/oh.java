package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellStoremodeProductBindingImpl.java */
/* loaded from: classes2.dex */
public final class oh extends nh implements c.a {
    public final mj.c L;
    public long M;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oh(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[6], (CardView) r0[0], (ImageView) r0[1], (TextView) r0[4], (TextView) r0[5], (ImageView) r0[2], (TextView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, null);
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i10;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        tl.a aVar = this.J;
        long j11 = 5 & j10;
        String str6 = null;
        if (j11 != 0) {
            if (aVar != null) {
                String str7 = aVar.f31719e;
                String str8 = aVar.f31723j;
                int i11 = aVar.f31722i;
                String str9 = aVar.f31717c;
                str2 = aVar.f31724k;
                str5 = str7;
                str6 = str9;
                i10 = i11;
                str3 = str8;
            } else {
                str5 = null;
                str2 = null;
                i10 = 0;
                str3 = null;
            }
            str4 = str5;
            str = str6;
            str6 = this.C.getResources().getString(R.string.text_quantity_colon) + String.valueOf(i10);
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        if (j11 != 0) {
            i1.i.c(this.C, str6);
            i1.i.c(this.F, str3);
            i1.i.c(this.G, str2);
            lj.b.l(this.H, str4, false, lj.m0.THUMBNAIL_SMALL, false, false, null);
            i1.i.c(this.I, str);
        }
        if ((j10 & 4) != 0) {
            this.E.setOnClickListener(this.L);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.M != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        tl.j jVar = this.K;
        tl.a item = this.J;
        if (jVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            jVar.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            jVar.A.c(item);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.nh
    public final void n0(tl.a aVar) {
        this.J = aVar;
        synchronized (this) {
            this.M |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.nh
    public final void o0(tl.j jVar) {
        this.K = jVar;
        synchronized (this) {
            this.M |= 2;
        }
        o(211);
        f0();
    }
}
