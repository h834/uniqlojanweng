package ij;

import android.text.SpannableString;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: ViewLiveStationBannerBindingImpl.java */
/* loaded from: classes2.dex */
public final class pv extends ov implements c.a {
    public final mj.c K;
    public long L;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pv(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[4], (ImageView) r0[3], (ImageView) r0[1], (TextView) r0[2], (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, null);
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 1);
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
        String str6;
        String str7;
        int i10;
        String str8;
        h1.n nVar;
        al.d dVar;
        al.d dVar2;
        String str9;
        al.d dVar3;
        String str10;
        String str11;
        String str12;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        zl.u uVar = this.I;
        Integer num = this.J;
        zk.d dVar4 = this.H;
        long j11 = 18 & j10;
        if (j11 != 0) {
            if (uVar != null) {
                dVar2 = uVar.f38938c;
                str9 = uVar.f38936a;
                dVar3 = uVar.f38939d;
                dVar = uVar.f38937b;
            } else {
                dVar = null;
                dVar2 = null;
                str9 = null;
                dVar3 = null;
            }
            if (dVar2 != null) {
                str3 = dVar2.f1203b;
                str10 = lj.o0.a(dVar2.f1202a);
            } else {
                str10 = null;
                str3 = null;
            }
            if (dVar3 != null) {
                str4 = dVar3.f1203b;
                str11 = lj.o0.a(dVar3.f1202a);
            } else {
                str11 = null;
                str4 = null;
            }
            if (dVar != null) {
                str12 = lj.o0.a(dVar.f1202a);
                str = dVar.f1203b;
            } else {
                str = null;
                str12 = null;
            }
            str6 = str11;
            str7 = str12;
            str5 = str9;
            str2 = str10;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
        }
        long j12 = j10 & 20;
        boolean z10 = false;
        if (j12 != 0) {
            i10 = h1.v.h0(num);
        } else {
            i10 = 0;
        }
        long j13 = j10 & 25;
        if (j13 != 0) {
            if (dVar4 != null) {
                nVar = dVar4.f38514s;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            }
        }
        boolean z11 = z10;
        if (j11 != 0) {
            if (h1.v.f15074v >= 4) {
                this.C.setContentDescription(str4);
                this.E.setContentDescription(str3);
                this.F.setContentDescription(str);
            }
            ImageView imageView = this.C;
            lj.b.l(imageView, str6, false, null, false, false, j.a.a(imageView.getContext(), R.drawable.ic_noimage_gray));
            ImageView imageView2 = this.E;
            String str13 = str5;
            lj.b.l(imageView2, str2, false, null, false, false, j.a.a(imageView2.getContext(), R.drawable.ic_noimage_gray));
            ImageView imageView3 = this.F;
            lj.b.l(imageView3, str7, false, null, false, false, j.a.a(imageView3.getContext(), R.drawable.ic_noimage_gray));
            TextView textView = this.G;
            Intrinsics.checkNotNullParameter(textView, "<this>");
            if (str13 != null) {
                if (str13.length() < 20) {
                    str8 = str13 + " " + str13 + " " + str13 + " ";
                } else {
                    str8 = str13 + " " + str13 + " ";
                }
                SpannableString spannableString = new SpannableString(str8);
                spannableString.setSpan(new ep.e(120.0f), str13.length(), str13.length() + 1, 33);
                if (str13.length() < 20) {
                    spannableString.setSpan(new ep.e(120.0f), str13.length() + str13.length() + 1, str13.length() + str13.length() + 1 + 1, 33);
                }
                spannableString.setSpan(new ep.e(30.0f), str8.length() - 1, str8.length(), 33);
                textView.setText(spannableString);
                textView.postDelayed(new o9.x(1), 0L);
            }
        }
        if (j12 != 0) {
            i1.j.e(this.D, i10);
        }
        if ((j10 & 16) != 0) {
            this.D.setOnClickListener(this.K);
        }
        if (j13 != 0) {
            lj.b.w(this.D, z11, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        zl.u liveStationBannerData = this.I;
        zk.d dVar = this.H;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            dVar.getClass();
            Intrinsics.checkNotNullParameter(liveStationBannerData, "liveStationBannerData");
            dVar.f38513r.c(new al.a(liveStationBannerData.f38945r, liveStationBannerData.f38942i, liveStationBannerData.f38943p));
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
            this.L |= 1;
        }
        return true;
    }

    @Override // ij.ov
    public final void n0(zl.u uVar) {
        this.I = uVar;
        synchronized (this) {
            this.L |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.ov
    public final void o0(Integer num) {
        this.J = num;
        synchronized (this) {
            this.L |= 4;
        }
        o(201);
        f0();
    }

    @Override // ij.ov
    public final void p0(zk.d dVar) {
        this.H = dVar;
        synchronized (this) {
            this.L |= 8;
        }
        o(207);
        f0();
    }
}
