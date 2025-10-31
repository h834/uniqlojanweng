package ij;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.uniqlo.sg.catalogue.R;
import java.util.Date;
import mj.c;

/* compiled from: CellCouponDetailBindingImpl.java */
/* loaded from: classes2.dex */
public final class l1 extends k1 implements c.a {
    public static final SparseIntArray M;
    public final mj.c K;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.coupon_detail_container, 9);
        sparseIntArray.put(R.id.coupon_image, 10);
        sparseIntArray.put(R.id.barrier, 11);
        sparseIntArray.put(R.id.coupon_expiration_hint_icon, 12);
        sparseIntArray.put(R.id.label_used, 13);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l1(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, (TextView) r14[1]);
        Object[] b02 = h1.v.b0(fVar, view, 14, null, M);
        TextView textView = (TextView) b02[5];
        TextView textView2 = (TextView) b02[4];
        TextView textView3 = (TextView) b02[7];
        TextView textView4 = (TextView) b02[6];
        TextView textView5 = (TextView) b02[3];
        TextView textView6 = (TextView) b02[2];
        Button button = (Button) b02[8];
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        ((CardView) b02[0]).setTag(null);
        this.J.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d8  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        int i11;
        Drawable drawable;
        int i12;
        int i13;
        String str;
        int i14;
        int i15;
        int i16;
        Date date;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        if ((j10 & 7) != 0) {
            long j11 = j10 & 5;
            if (j11 != 0) {
                if (j11 != 0) {
                    j10 = j10 | 8 | 32 | 128 | 512 | 2048 | 8192 | 32768 | 131072 | 524288;
                }
                i10 = h1.v.I(this.G, R.color.primary_red);
                str = this.I.getResources().getString(R.string.text_usecoupon_button);
                i14 = h1.v.I(this.C, R.color.tertiary_gray_500);
                i16 = h1.v.I(this.J, R.color.primary_black);
                drawable = j.a.a(this.I.getContext(), R.drawable.frame_solid_black_no_rounded);
                i12 = h1.v.I(this.E, R.color.tertiary_gray_500);
                i15 = h1.v.I(this.D, R.color.primary_black);
                i13 = h1.v.I(this.F, R.color.primary_black);
                i11 = h1.v.I(this.H, R.color.primary_black);
                if ((5 & j10) == 0) {
                    i1.i.c(this.C, null);
                    this.C.setTextColor(i14);
                    this.D.setTextColor(i15);
                    i1.i.c(this.E, null);
                    this.E.setTextColor(i12);
                    this.F.setTextColor(i13);
                    this.G.setTextColor(i10);
                    this.H.setTextColor(i11);
                    this.I.setBackground(drawable);
                    i1.i.c(this.I, str);
                    date = null;
                    i1.i.c(this.J, null);
                    this.J.setTextColor(i16);
                } else {
                    date = null;
                }
                if ((7 & j10) != 0) {
                    lj.b.g(this.G, date, Boolean.FALSE);
                }
                if ((j10 & 4) == 0) {
                    TextView textView = this.H;
                    i1.i.c(textView, textView.getResources().getString(R.string.text_coupon_until_date, ""));
                    this.I.setOnClickListener(this.K);
                    return;
                }
                return;
            }
        }
        i10 = 0;
        i11 = 0;
        drawable = null;
        i12 = 0;
        i13 = 0;
        str = null;
        i14 = 0;
        i15 = 0;
        i16 = 0;
        if ((5 & j10) == 0) {
        }
        if ((7 & j10) != 0) {
        }
        if ((j10 & 4) == 0) {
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
            this.L = 4L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
    }
}
