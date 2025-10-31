package com.fastretailing.design.widget.rangeview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.fastretailing.design.widget.rangeview.SimpleRangeView;
import f9.g;
import f9.i;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mp.t;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import ts.h;
import v0.e0;
import v0.p0;
import zr.p;

/* compiled from: SimpleRangeView.kt */
@Metadata
/* loaded from: classes.dex */
public class SimpleRangeView extends View {
    public static final /* synthetic */ h<Object>[] M0;
    public static final int N0;
    public static final int O0;
    public static final int P0;
    public static final int Q0;
    public static final int R0;
    public static final int S0;
    public static final int T0;
    public static final int U0;
    public static final int V0;
    public static final int W0;
    public static final int X0;
    public static final int Y0;
    public static final int Z0;

    /* renamed from: a1, reason: collision with root package name */
    public static final int f8192a1;

    /* renamed from: b1, reason: collision with root package name */
    public static final float f8193b1;

    /* renamed from: c1, reason: collision with root package name */
    public static final float f8194c1;

    /* renamed from: d1, reason: collision with root package name */
    public static final float f8195d1;

    /* renamed from: e1, reason: collision with root package name */
    public static final float f8196e1;

    /* renamed from: f1, reason: collision with root package name */
    public static final float f8197f1;

    /* renamed from: g1, reason: collision with root package name */
    public static final float f8198g1;

    /* renamed from: h1, reason: collision with root package name */
    public static final float f8199h1;

    /* renamed from: i1, reason: collision with root package name */
    public static final float f8200i1;

    /* renamed from: j1, reason: collision with root package name */
    public static final float f8201j1;

    /* renamed from: k1, reason: collision with root package name */
    public static final float f8202k1;

    /* renamed from: l1, reason: collision with root package name */
    public static final float f8203l1;

    /* renamed from: m1, reason: collision with root package name */
    public static final float f8204m1;

    /* renamed from: n1, reason: collision with root package name */
    public static final float f8205n1;

    /* renamed from: o1, reason: collision with root package name */
    public static final int f8206o1;

    /* renamed from: p1, reason: collision with root package name */
    public static final int f8207p1;

    /* renamed from: q1, reason: collision with root package name */
    public static final int f8208q1;
    public static final boolean r1;

    /* renamed from: s1, reason: collision with root package name */
    public static final boolean f8209s1;
    public static final boolean t1;

    /* renamed from: u1, reason: collision with root package name */
    public static final boolean f8210u1;

    /* renamed from: v1, reason: collision with root package name */
    public static final float f8211v1;

    /* renamed from: w1, reason: collision with root package name */
    public static final float f8212w1;

    /* renamed from: x1, reason: collision with root package name */
    public static final float f8213x1;

    @NotNull
    public final i A;
    public float A0;

    @NotNull
    public final i B;
    public float B0;

    @NotNull
    public final i C;
    public float C0;

    @NotNull
    public final i D;
    public float D0;

    @NotNull
    public final i E;
    public float E0;

    @NotNull
    public final i F;
    public boolean F0;

    @NotNull
    public final i G;
    public boolean G0;

    @NotNull
    public final i H;
    public boolean H0;

    @NotNull
    public final i I;
    public int I0;

    @NotNull
    public final i J;
    public Bitmap J0;

    @NotNull
    public final i K;

    @NotNull
    public final ValueAnimator K0;

    @NotNull
    public final i L;

    @NotNull
    public final ValueAnimator L0;

    @NotNull
    public final i M;

    @NotNull
    public final i N;

    @NotNull
    public final i O;

    @NotNull
    public final i P;
    public float Q;

    @NotNull
    public final f9.e R;

    @NotNull
    public final f9.e S;

    @NotNull
    public final f9.e T;

    @NotNull
    public final f9.e U;

    @NotNull
    public final f9.e V;

    @NotNull
    public final f9.e W;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final f9.h f8214a;

    /* renamed from: a0, reason: collision with root package name */
    @NotNull
    public final f9.e f8215a0;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final f9.h f8216b;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f8217b0;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final f9.h f8218c;

    /* renamed from: c0, reason: collision with root package name */
    @NotNull
    public final f9.e f8219c0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final f9.h f8220d;

    /* renamed from: d0, reason: collision with root package name */
    @NotNull
    public final f9.e f8221d0;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final f9.h f8222e;

    @NotNull
    public final f9.e e0;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final f9.h f8223f;

    /* renamed from: f0, reason: collision with root package name */
    @NotNull
    public final f9.e f8224f0;

    @NotNull
    public final f9.e g0;

    /* renamed from: h0, reason: collision with root package name */
    public a f8225h0;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final f9.h f8226i;

    /* renamed from: i0, reason: collision with root package name */
    public c f8227i0;

    /* renamed from: j0, reason: collision with root package name */
    public Paint f8228j0;

    /* renamed from: k0, reason: collision with root package name */
    public Paint f8229k0;

    /* renamed from: l0, reason: collision with root package name */
    public Paint f8230l0;

    /* renamed from: m0, reason: collision with root package name */
    public Paint f8231m0;

    /* renamed from: n0, reason: collision with root package name */
    public Paint f8232n0;

    /* renamed from: o0, reason: collision with root package name */
    public Paint f8233o0;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final f9.h f8234p;

    /* renamed from: p0, reason: collision with root package name */
    public Paint f8235p0;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final f9.h f8236q;

    /* renamed from: q0, reason: collision with root package name */
    public Paint f8237q0;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final f9.h f8238r;

    /* renamed from: r0, reason: collision with root package name */
    public Paint f8239r0;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final f9.h f8240s;

    /* renamed from: s0, reason: collision with root package name */
    public Paint f8241s0;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final f9.h f8242t;

    /* renamed from: t0, reason: collision with root package name */
    public Paint f8243t0;

    @NotNull
    public final f9.h u;

    /* renamed from: u0, reason: collision with root package name */
    public Paint f8244u0;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final f9.h f8245v;

    /* renamed from: v0, reason: collision with root package name */
    public Paint f8246v0;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final f9.h f8247w;

    /* renamed from: w0, reason: collision with root package name */
    public Paint f8248w0;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final i f8249x;

    /* renamed from: x0, reason: collision with root package name */
    public Paint f8250x0;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final i f8251y;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final f<Float> f8252y0;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final i f8253z;

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final f<Float> f8254z0;

    /* compiled from: SimpleRangeView.kt */
    /* loaded from: classes.dex */
    public interface a {
        void a(@NotNull SimpleRangeView simpleRangeView, int i10, int i11);
    }

    /* compiled from: SimpleRangeView.kt */
    /* loaded from: classes.dex */
    public interface b {
    }

    /* compiled from: SimpleRangeView.kt */
    /* loaded from: classes.dex */
    public interface c {
        void a(@NotNull SimpleRangeView simpleRangeView, int i10);

        void b(@NotNull SimpleRangeView simpleRangeView, int i10);
    }

    /* compiled from: SimpleRangeView.kt */
    /* loaded from: classes.dex */
    public static final class d extends View.BaseSavedState {

        @NotNull
        public static final Parcelable.ClassLoaderCreator<d> CREATOR = new a();
        public float A;
        public float B;
        public float C;
        public float D;
        public float E;
        public float F;
        public float G;
        public float H;
        public float I;
        public float J;
        public float K;
        public float L;
        public int M;
        public int N;
        public int O;
        public int P;
        public int Q;
        public int R;
        public int S;
        public boolean T;
        public boolean U;
        public boolean V;
        public boolean W;
        public boolean X;
        public boolean Y;

        /* renamed from: a, reason: collision with root package name */
        public int f8255a;

        /* renamed from: b, reason: collision with root package name */
        public int f8256b;

        /* renamed from: c, reason: collision with root package name */
        public int f8257c;

        /* renamed from: d, reason: collision with root package name */
        public int f8258d;

        /* renamed from: e, reason: collision with root package name */
        public int f8259e;

        /* renamed from: f, reason: collision with root package name */
        public int f8260f;

        /* renamed from: i, reason: collision with root package name */
        public int f8261i;

        /* renamed from: p, reason: collision with root package name */
        public int f8262p;

        /* renamed from: q, reason: collision with root package name */
        public int f8263q;

        /* renamed from: r, reason: collision with root package name */
        public int f8264r;

        /* renamed from: s, reason: collision with root package name */
        public int f8265s;

        /* renamed from: t, reason: collision with root package name */
        public int f8266t;
        public int u;

        /* renamed from: v, reason: collision with root package name */
        public int f8267v;

        /* renamed from: w, reason: collision with root package name */
        public float f8268w;

        /* renamed from: x, reason: collision with root package name */
        public float f8269x;

        /* renamed from: y, reason: collision with root package name */
        public float f8270y;

        /* renamed from: z, reason: collision with root package name */
        public float f8271z;

        /* compiled from: SimpleRangeView.kt */
        /* loaded from: classes.dex */
        public static final class a implements Parcelable.ClassLoaderCreator<d> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel input) {
                Intrinsics.checkNotNullParameter(input, "input");
                return null;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new d[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final d createFromParcel(Parcel source, ClassLoader loader) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(loader, "loader");
                return new d(source, loader);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull Parcelable superState) {
            super(superState);
            Intrinsics.checkNotNullParameter(superState, "superState");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel output, int i10) {
            Intrinsics.checkNotNullParameter(output, "output");
            super.writeToParcel(output, i10);
            output.writeInt(this.f8255a);
            output.writeInt(this.f8256b);
            output.writeInt(this.f8257c);
            output.writeInt(this.f8258d);
            output.writeInt(this.f8259e);
            output.writeInt(this.f8260f);
            output.writeInt(this.f8261i);
            output.writeInt(this.f8262p);
            output.writeInt(this.f8263q);
            output.writeInt(this.f8264r);
            output.writeInt(this.f8265s);
            output.writeInt(this.f8266t);
            output.writeInt(this.u);
            output.writeInt(this.f8267v);
            output.writeFloat(this.f8268w);
            output.writeFloat(this.f8269x);
            output.writeFloat(this.f8270y);
            output.writeFloat(this.f8271z);
            output.writeFloat(this.A);
            output.writeFloat(this.B);
            output.writeFloat(this.C);
            output.writeFloat(this.D);
            output.writeFloat(this.E);
            output.writeFloat(this.F);
            output.writeFloat(this.G);
            output.writeFloat(this.H);
            output.writeFloat(this.I);
            output.writeFloat(this.J);
            output.writeFloat(this.K);
            output.writeFloat(this.L);
            output.writeInt(this.M);
            output.writeInt(this.N);
            output.writeInt(this.O);
            output.writeInt(this.P);
            output.writeInt(this.Q);
            output.writeInt(this.R);
            output.writeInt(this.S);
            output.writeInt(this.T ? 1 : 0);
            output.writeInt(this.U ? 1 : 0);
            output.writeInt(this.V ? 1 : 0);
            output.writeInt(this.W ? 1 : 0);
            output.writeInt(this.X ? 1 : 0);
            output.writeInt(this.Y ? 1 : 0);
        }

        public d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8255a = parcel.readInt();
            this.f8256b = parcel.readInt();
            this.f8257c = parcel.readInt();
            this.f8258d = parcel.readInt();
            this.f8259e = parcel.readInt();
            this.f8260f = parcel.readInt();
            this.f8261i = parcel.readInt();
            this.f8262p = parcel.readInt();
            this.f8263q = parcel.readInt();
            this.f8264r = parcel.readInt();
            this.f8265s = parcel.readInt();
            this.f8266t = parcel.readInt();
            this.u = parcel.readInt();
            this.f8267v = parcel.readInt();
            this.f8268w = parcel.readFloat();
            this.f8269x = parcel.readFloat();
            this.f8270y = parcel.readFloat();
            this.f8271z = parcel.readFloat();
            this.A = parcel.readFloat();
            this.B = parcel.readFloat();
            this.C = parcel.readFloat();
            this.D = parcel.readFloat();
            this.E = parcel.readFloat();
            this.F = parcel.readFloat();
            this.G = parcel.readFloat();
            this.H = parcel.readFloat();
            this.I = parcel.readFloat();
            this.J = parcel.readFloat();
            this.K = parcel.readFloat();
            this.L = parcel.readFloat();
            this.M = parcel.readInt();
            this.N = parcel.readInt();
            this.O = parcel.readInt();
            this.P = parcel.readInt();
            this.Q = parcel.readInt();
            this.R = parcel.readInt();
            this.S = parcel.readInt();
            this.T = parcel.readInt() == 1;
            this.U = parcel.readInt() == 1;
            this.V = parcel.readInt() == 1;
            this.W = parcel.readInt() == 1;
            this.X = parcel.readInt() == 1;
            this.Y = parcel.readInt() == 1;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SimpleRangeView.kt */
    /* loaded from: classes.dex */
    public static final class e {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ e[] $VALUES;
        public static final e ACTIVE = new e("ACTIVE", 0);
        public static final e ACTIVE_THUMB = new e("ACTIVE_THUMB", 1);
        public static final e FIXED = new e("FIXED", 2);
        public static final e FIXED_THUMB = new e("FIXED_THUMB", 3);
        public static final e NORMAL = new e("NORMAL", 4);

        private static final /* synthetic */ e[] $values() {
            return new e[]{ACTIVE, ACTIVE_THUMB, FIXED, FIXED_THUMB, NORMAL};
        }

        static {
            e[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private e(String str, int i10) {
        }

        @NotNull
        public static fs.a<e> getEntries() {
            return $ENTRIES;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    /* compiled from: SimpleRangeView.kt */
    /* loaded from: classes.dex */
    public static final class f<T> {

        /* renamed from: a, reason: collision with root package name */
        public T f8272a;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Float f10) {
            this.f8272a = f10;
        }
    }

    static {
        l lVar = new l(SimpleRangeView.class, "labelColor", "getLabelColor()I");
        z.f23717a.getClass();
        M0 = new h[]{lVar, new l(SimpleRangeView.class, "activeLabelColor", "getActiveLabelColor()I"), new l(SimpleRangeView.class, "activeThumbLabelColor", "getActiveThumbLabelColor()I"), new l(SimpleRangeView.class, "fixedLabelColor", "getFixedLabelColor()I"), new l(SimpleRangeView.class, "fixedThumbLabelColor", "getFixedThumbLabelColor()I"), new l(SimpleRangeView.class, "lineColor", "getLineColor()I"), new l(SimpleRangeView.class, "activeLineColor", "getActiveLineColor()I"), new l(SimpleRangeView.class, "fixedLineColor", "getFixedLineColor()I"), new l(SimpleRangeView.class, "tickColor", "getTickColor()I"), new l(SimpleRangeView.class, "activeTickColor", "getActiveTickColor()I"), new l(SimpleRangeView.class, "fixedTickColor", "getFixedTickColor()I"), new l(SimpleRangeView.class, "activeThumbColor", "getActiveThumbColor()I"), new l(SimpleRangeView.class, "activeFocusThumbColor", "getActiveFocusThumbColor()I"), new l(SimpleRangeView.class, "fixedThumbColor", "getFixedThumbColor()I"), new l(SimpleRangeView.class, "activeFocusThumbAlpha", "getActiveFocusThumbAlpha()F"), new l(SimpleRangeView.class, "lineThickness", "getLineThickness()F"), new l(SimpleRangeView.class, "activeLineThickness", "getActiveLineThickness()F"), new l(SimpleRangeView.class, "fixedLineThickness", "getFixedLineThickness()F"), new l(SimpleRangeView.class, "tickRadius", "getTickRadius()F"), new l(SimpleRangeView.class, "tickMode", "getTickMode()I"), new l(SimpleRangeView.class, "tickHeight", "getTickHeight()F"), new l(SimpleRangeView.class, "tickWidth", "getTickWidth()F"), new l(SimpleRangeView.class, "thumbDrawable", "getThumbDrawable()I"), new l(SimpleRangeView.class, "thumbSize", "getThumbSize()F"), new l(SimpleRangeView.class, "activeThumbFocusRadius", "getActiveThumbFocusRadius()F"), new l(SimpleRangeView.class, "activeThumbRadius", "getActiveThumbRadius()F"), new l(SimpleRangeView.class, "activeTickRadius", "getActiveTickRadius()F"), new l(SimpleRangeView.class, "fixedThumbRadius", "getFixedThumbRadius()F"), new l(SimpleRangeView.class, "fixedTickRadius", "getFixedTickRadius()F"), new l(SimpleRangeView.class, "labelFontSize", "getLabelFontSize()F"), new l(SimpleRangeView.class, "labelMarginBottom", "getLabelMarginBottom()F"), new l(SimpleRangeView.class, "minDistanceBetweenLabels", "getMinDistanceBetweenLabels()F"), new l(SimpleRangeView.class, "innerRangePaddingLeft", "getInnerRangePaddingLeft()F"), new l(SimpleRangeView.class, "innerRangePaddingRight", "getInnerRangePaddingRight()F"), new l(SimpleRangeView.class, "count", "getCount()I"), new l(SimpleRangeView.class, "start", "getStart()I"), new l(SimpleRangeView.class, "end", "getEnd()I"), new l(SimpleRangeView.class, "minDistance", "getMinDistance()I"), new l(SimpleRangeView.class, "maxDistance", "getMaxDistance()I"), new l(SimpleRangeView.class, "startFixed", "getStartFixed()I"), new l(SimpleRangeView.class, "endFixed", "getEndFixed()I"), new l(SimpleRangeView.class, "showFixedLine", "getShowFixedLine()Z"), new l(SimpleRangeView.class, "showTicks", "getShowTicks()Z"), new l(SimpleRangeView.class, "showActiveTicks", "getShowActiveTicks()Z"), new l(SimpleRangeView.class, "showFixedTicks", "getShowFixedTicks()Z"), new l(SimpleRangeView.class, "showLabels", "getShowLabels()Z")};
        N0 = Color.parseColor("#C5C5C5");
        O0 = Color.parseColor("#0C6CE1");
        P0 = Color.parseColor("#0F7BFF");
        Q0 = Color.parseColor("#C5C5C5");
        R0 = Color.parseColor("#C5C5C5");
        S0 = Color.parseColor("#F7F7F7");
        T0 = Color.parseColor("#0C6CE1");
        U0 = Color.parseColor("#E3E3E3");
        V0 = Color.parseColor("#dd3535");
        W0 = Color.parseColor("#FFFFFF");
        X0 = Color.parseColor("#C5C5C5");
        int parseColor = Color.parseColor("#0F7BFF");
        Y0 = parseColor;
        Z0 = parseColor;
        f8192a1 = Color.parseColor("#E3E3E3");
        f8193b1 = 1.0f;
        f8194c1 = 4.0f;
        f8195d1 = 6.0f;
        f8196e1 = 6.0f;
        f8197f1 = 14.0f;
        f8198g1 = 10.0f;
        f8199h1 = 10.0f;
        f8200i1 = 1.0f;
        f8201j1 = 1.0f;
        f8202k1 = 1.0f;
        f8203l1 = 16.0f;
        f8204m1 = 16.0f;
        f8205n1 = 16.0f;
        f8206o1 = 10;
        f8207p1 = 9;
        f8208q1 = 1;
        r1 = true;
        f8209s1 = true;
        t1 = true;
        f8210u1 = true;
        f8211v1 = 16.0f;
        f8212w1 = 20.0f;
        f8213x1 = 12.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleRangeView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        boolean z10;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f8214a = new f9.h(Integer.valueOf(N0), this);
        this.f8216b = new f9.h(Integer.valueOf(O0), this);
        this.f8218c = new f9.h(Integer.valueOf(P0), this);
        this.f8220d = new f9.h(Integer.valueOf(Q0), this);
        this.f8222e = new f9.h(Integer.valueOf(R0), this);
        this.f8223f = new f9.h(Integer.valueOf(S0), this);
        this.f8226i = new f9.h(Integer.valueOf(T0), this);
        this.f8234p = new f9.h(Integer.valueOf(U0), this);
        this.f8236q = new f9.h(Integer.valueOf(V0), this);
        this.f8238r = new f9.h(Integer.valueOf(W0), this);
        this.f8240s = new f9.h(Integer.valueOf(X0), this);
        this.f8242t = new f9.h(Integer.valueOf(Y0), this);
        this.u = new f9.h(Integer.valueOf(Z0), this);
        this.f8245v = new f9.h(Integer.valueOf(f8192a1), this);
        this.f8247w = new f9.h(Float.valueOf(f8193b1), this);
        Float valueOf = Float.valueOf(0.0f);
        this.f8249x = new i(valueOf, this);
        this.f8251y = new i(valueOf, this);
        this.f8253z = new i(valueOf, this);
        this.A = new i(valueOf, this);
        this.B = new i(0, this);
        this.C = new i(valueOf, this);
        this.D = new i(valueOf, this);
        this.E = new i(0, this);
        this.F = new i(valueOf, this);
        this.G = new i(valueOf, this);
        this.H = new i(valueOf, this);
        this.I = new i(valueOf, this);
        this.J = new i(valueOf, this);
        this.K = new i(valueOf, this);
        this.L = new i(valueOf, this);
        this.M = new i(valueOf, this);
        this.N = new i(valueOf, this);
        this.O = new i(valueOf, this);
        this.P = new i(valueOf, this);
        this.R = m(this, Integer.valueOf(f8206o1));
        this.S = new f9.e(0, new g(this), this);
        this.T = new f9.e(Integer.valueOf(f8207p1), new f9.d(this), this);
        this.U = m(this, Integer.valueOf(f8208q1));
        this.V = m(this, 0);
        this.W = m(this, 0);
        this.f8215a0 = m(this, 0);
        this.f8217b0 = false;
        this.f8219c0 = m(this, Boolean.FALSE);
        this.f8221d0 = m(this, Boolean.valueOf(r1));
        this.e0 = m(this, Boolean.valueOf(f8209s1));
        this.f8224f0 = m(this, Boolean.valueOf(t1));
        this.g0 = m(this, Boolean.valueOf(f8210u1));
        this.f8252y0 = new f<>(valueOf);
        this.f8254z0 = new f<>(valueOf);
        float f10 = getContext().getResources().getDisplayMetrics().density;
        setLineThickness(f8194c1 * f10);
        setActiveLineThickness(f8195d1 * f10);
        setFixedLineThickness(f8196e1 * f10);
        setActiveThumbRadius(f8198g1 * f10);
        setActiveThumbFocusRadius(f8197f1 * f10);
        setFixedThumbRadius(f8199h1 * f10);
        setTickRadius(f8200i1 * f10);
        setTickMode(0);
        setTickHeight(6.0f * f10);
        setTickWidth(2.0f * f10);
        setThumbSize(24.0f * f10);
        setActiveTickRadius(f8201j1 * f10);
        setFixedTickRadius(f8202k1 * f10);
        setLabelMarginBottom(f8211v1 * f10);
        setLabelFontSize(f8213x1 * f10);
        setMinDistanceBetweenLabels(f8212w1 * f10);
        setInnerRangePadding(f8203l1 * f10);
        setInnerRangePaddingLeft(f8204m1 * f10);
        setInnerRangePaddingRight(f8205n1 * f10);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f23551a, 0, 0);
            Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
            setLabelColor(obtainStyledAttributes.getColor(25, getLabelColor()));
            setActiveLabelColor(obtainStyledAttributes.getColor(2, getActiveLabelColor()));
            setActiveThumbLabelColor(obtainStyledAttributes.getColor(7, getActiveThumbLabelColor()));
            setFixedLabelColor(obtainStyledAttributes.getColor(14, getFixedLabelColor()));
            setFixedThumbLabelColor(obtainStyledAttributes.getColor(18, getFixedThumbLabelColor()));
            setLineColor(obtainStyledAttributes.getColor(28, getLineColor()));
            setActiveLineColor(obtainStyledAttributes.getColor(3, getActiveLineColor()));
            setFixedLineColor(obtainStyledAttributes.getColor(15, getFixedLineColor()));
            setTickColor(obtainStyledAttributes.getColor(43, getTickColor()));
            setActiveTickColor(obtainStyledAttributes.getColor(9, getActiveTickColor()));
            setFixedTickColor(obtainStyledAttributes.getColor(20, getFixedTickColor()));
            setActiveThumbColor(obtainStyledAttributes.getColor(5, getActiveThumbColor()));
            setActiveFocusThumbColor(obtainStyledAttributes.getColor(1, getActiveThumbColor()));
            setFixedThumbColor(obtainStyledAttributes.getColor(17, getFixedThumbColor()));
            setActiveFocusThumbAlpha(obtainStyledAttributes.getFloat(0, getActiveFocusThumbAlpha()));
            setLineThickness(obtainStyledAttributes.getDimension(29, getLineThickness()));
            setActiveLineThickness(obtainStyledAttributes.getDimension(4, getActiveLineThickness()));
            setFixedLineThickness(obtainStyledAttributes.getDimension(16, getFixedLineThickness()));
            setActiveThumbRadius(obtainStyledAttributes.getDimension(8, getActiveThumbRadius()));
            setActiveThumbFocusRadius(obtainStyledAttributes.getDimension(6, getActiveThumbFocusRadius()));
            setFixedThumbRadius(obtainStyledAttributes.getDimension(19, getFixedThumbRadius()));
            setTickRadius(obtainStyledAttributes.getDimension(46, getTickRadius()));
            setTickMode(obtainStyledAttributes.getInt(45, getTickMode()));
            setTickHeight(obtainStyledAttributes.getDimension(44, getTickHeight()));
            setTickWidth(obtainStyledAttributes.getDimension(47, getTickWidth()));
            setThumbDrawable(obtainStyledAttributes.getResourceId(41, getThumbDrawable()));
            setThumbSize(obtainStyledAttributes.getDimension(42, getThumbSize()));
            setActiveTickRadius(obtainStyledAttributes.getDimension(10, getActiveTickRadius()));
            setFixedTickRadius(obtainStyledAttributes.getDimension(21, getFixedTickRadius()));
            setLabelMarginBottom(obtainStyledAttributes.getDimension(27, getLabelMarginBottom()));
            setLabelFontSize(obtainStyledAttributes.getDimension(26, getLabelFontSize()));
            setMinDistanceBetweenLabels(obtainStyledAttributes.getDimension(32, getMinDistanceBetweenLabels()));
            setInnerRangePadding(Math.max(b(), obtainStyledAttributes.getDimension(22, this.Q)));
            setInnerRangePaddingLeft(Math.max(b(), obtainStyledAttributes.getDimension(23, this.Q)));
            setInnerRangePaddingRight(Math.max(b(), obtainStyledAttributes.getDimension(24, this.Q)));
            setCount(obtainStyledAttributes.getInt(11, getCount()));
            setStartFixed(obtainStyledAttributes.getInt(40, getStartFixed()));
            setEndFixed(obtainStyledAttributes.getInt(13, getEndFixed()));
            setStart(obtainStyledAttributes.getInt(39, getStart()));
            setEnd(obtainStyledAttributes.getInt(12, getEnd()));
            setMinDistance(obtainStyledAttributes.getInt(31, getMinDistance()));
            setMaxDistance(obtainStyledAttributes.getInt(30, getMaxDistance()));
            this.f8217b0 = obtainStyledAttributes.getBoolean(33, this.f8217b0);
            setShowFixedLine(obtainStyledAttributes.getBoolean(35, getShowFixedLine()));
            setShowTicks(obtainStyledAttributes.getBoolean(38, getShowTicks()));
            setShowActiveTicks(obtainStyledAttributes.getBoolean(34, getShowActiveTicks()));
            setShowFixedTicks(obtainStyledAttributes.getBoolean(36, getShowFixedTicks()));
            setShowLabels(obtainStyledAttributes.getBoolean(37, getShowLabels()));
            obtainStyledAttributes.recycle();
        }
        k();
        int thumbDrawable = getThumbDrawable();
        if (getThumbSize() > 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (thumbDrawable != 0 && getResources() != null) {
                Drawable drawable = getResources().getDrawable(thumbDrawable, null);
                Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                int thumbSize = (int) getThumbSize();
                int thumbSize2 = (int) getThumbSize();
                if (drawable instanceof BitmapDrawable) {
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                    if (bitmapDrawable.getBitmap() != null && bitmapDrawable.getBitmap().getHeight() > 0) {
                        Matrix matrix = new Matrix();
                        matrix.postScale((thumbSize * 1.0f) / bitmapDrawable.getBitmap().getWidth(), (thumbSize2 * 1.0f) / bitmapDrawable.getBitmap().getHeight());
                        bitmap = Bitmap.createBitmap(bitmapDrawable.getBitmap(), 0, 0, bitmapDrawable.getBitmap().getWidth(), bitmapDrawable.getBitmap().getHeight(), matrix, true);
                        Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
                    } else {
                        bitmap = bitmapDrawable.getBitmap();
                        Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
                    }
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(thumbSize <= 0 ? 1 : thumbSize, thumbSize2 > 0 ? thumbSize2 : 1, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(createBitmap);
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    drawable.draw(canvas);
                    requestLayout();
                    bitmap = createBitmap;
                }
                this.J0 = bitmap;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(ofFloat, "ofFloat(...)");
            this.K0 = ofFloat;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(ofFloat2, "ofFloat(...)");
            this.L0 = ofFloat2;
            return;
        }
        throw new IllegalArgumentException("please set thumbWidth and thumbHeight first!".toString());
    }

    public static void f(@NotNull Canvas canvas, float f10, float f11, float f12, float f13, @NotNull Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.drawRect(f10, f11, f10 + f12, f11 + f13, paint);
    }

    private final int getMaximalDistance() {
        if (getMaxDistance() > 0) {
            return getMaxDistance();
        }
        return getCount();
    }

    private final int getMinimalDistance() {
        if (getMinDistance() > 0) {
            return getMinDistance();
        }
        return 0;
    }

    private final float getPositionY() {
        return this.A0;
    }

    public static f9.e m(SimpleRangeView simpleRangeView, Object obj) {
        f9.f fVar = f9.f.f13640a;
        simpleRangeView.getClass();
        return new f9.e(obj, fVar, simpleRangeView);
    }

    public final float a() {
        float b9 = b() * 2;
        Float C = zr.z.C(p.e(Float.valueOf(getLineThickness()), Float.valueOf(getActiveLineThickness()), Float.valueOf(getFixedLineThickness())));
        Intrinsics.c(C);
        return Math.max(b9, C.floatValue());
    }

    public final float b() {
        Float C = zr.z.C(p.e(Float.valueOf(getTickRadius()), Float.valueOf(getFixedTickRadius()), Float.valueOf(getActiveTickRadius()), Float.valueOf(getActiveThumbRadius()), Float.valueOf(getFixedThumbRadius()), Float.valueOf(getActiveThumbFocusRadius())));
        Intrinsics.c(C);
        return C.floatValue();
    }

    public final int c(int i10) {
        if (getShowFixedLine()) {
            if (i10 < getStartFixed()) {
                return getStartFixed();
            }
            if (i10 > getEndFixed()) {
                return getEndFixed();
            }
            return i10;
        }
        if (i10 < 0) {
            return 0;
        }
        if (i10 >= getCount()) {
            return getCount() - 1;
        }
        return i10;
    }

    public final void d(@NotNull Canvas canvas, int i10, @NotNull f<Float> size) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(size, "size");
        float j10 = j(i10);
        if (size.f8272a.floatValue() > 0.0f) {
            float positionY = getPositionY();
            float floatValue = size.f8272a.floatValue();
            Paint paint = this.f8239r0;
            if (paint != null) {
                canvas.drawCircle(j10, positionY, floatValue, paint);
            } else {
                Intrinsics.k("paintActiveFocusThumb");
                throw null;
            }
        }
        float positionY2 = getPositionY();
        float activeThumbRadius = getActiveThumbRadius();
        Paint paint2 = this.f8235p0;
        if (paint2 != null) {
            canvas.drawCircle(j10, positionY2, activeThumbRadius, paint2);
            if (getShowActiveTicks()) {
                float positionY3 = getPositionY();
                float activeTickRadius = getActiveTickRadius();
                Paint paint3 = this.f8233o0;
                if (paint3 != null) {
                    canvas.drawCircle(j10, positionY3, activeTickRadius, paint3);
                    return;
                } else {
                    Intrinsics.k("paintActiveTick");
                    throw null;
                }
            }
            return;
        }
        Intrinsics.k("paintActiveThumb");
        throw null;
    }

    public final void e(@NotNull Canvas canvas, @NotNull e state, @NotNull Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(paint, "paint");
        getShowLabels();
    }

    public final void g(float f10, float f11, float f12, Canvas canvas, Paint paint) {
        if (getTickMode() == 0) {
            canvas.drawCircle(f10, f11, f12, paint);
        } else {
            float f13 = 2;
            canvas.drawRect(new RectF(f10, f11 - (getTickHeight() / f13), getTickWidth() + f10, (getTickHeight() / f13) + f11), paint);
        }
    }

    public final float getActiveFocusThumbAlpha() {
        return ((Number) this.f8247w.b(this, M0[14])).floatValue();
    }

    public final int getActiveFocusThumbColor() {
        return ((Number) this.u.b(this, M0[12])).intValue();
    }

    public final int getActiveLabelColor() {
        return ((Number) this.f8216b.b(this, M0[1])).intValue();
    }

    public final int getActiveLineColor() {
        return ((Number) this.f8226i.b(this, M0[6])).intValue();
    }

    public final float getActiveLineThickness() {
        return ((Number) this.f8251y.b(this, M0[16])).floatValue();
    }

    public final int getActiveThumbColor() {
        return ((Number) this.f8242t.b(this, M0[11])).intValue();
    }

    public final float getActiveThumbFocusRadius() {
        return ((Number) this.G.b(this, M0[24])).floatValue();
    }

    public final int getActiveThumbLabelColor() {
        return ((Number) this.f8218c.b(this, M0[2])).intValue();
    }

    public final float getActiveThumbRadius() {
        return ((Number) this.H.b(this, M0[25])).floatValue();
    }

    public final int getActiveTickColor() {
        return ((Number) this.f8238r.b(this, M0[9])).intValue();
    }

    public final float getActiveTickRadius() {
        return ((Number) this.I.b(this, M0[26])).floatValue();
    }

    public final int getCount() {
        return ((Number) this.R.a(this, M0[34])).intValue();
    }

    public final int getEnd() {
        return ((Number) this.T.a(this, M0[36])).intValue();
    }

    public final int getEndFixed() {
        return ((Number) this.f8215a0.a(this, M0[40])).intValue();
    }

    public final int getFixedLabelColor() {
        return ((Number) this.f8220d.b(this, M0[3])).intValue();
    }

    public final int getFixedLineColor() {
        return ((Number) this.f8234p.b(this, M0[7])).intValue();
    }

    public final float getFixedLineThickness() {
        return ((Number) this.f8253z.b(this, M0[17])).floatValue();
    }

    public final int getFixedThumbColor() {
        return ((Number) this.f8245v.b(this, M0[13])).intValue();
    }

    public final int getFixedThumbLabelColor() {
        return ((Number) this.f8222e.b(this, M0[4])).intValue();
    }

    public final float getFixedThumbRadius() {
        return ((Number) this.J.b(this, M0[27])).floatValue();
    }

    public final int getFixedTickColor() {
        return ((Number) this.f8240s.b(this, M0[10])).intValue();
    }

    public final float getFixedTickRadius() {
        return ((Number) this.K.b(this, M0[28])).floatValue();
    }

    public final float getInnerRangePadding() {
        return this.Q;
    }

    public final float getInnerRangePaddingLeft() {
        return ((Number) this.O.b(this, M0[32])).floatValue();
    }

    public final float getInnerRangePaddingRight() {
        return ((Number) this.P.b(this, M0[33])).floatValue();
    }

    public final int getLabelColor() {
        return ((Number) this.f8214a.b(this, M0[0])).intValue();
    }

    public final float getLabelFontSize() {
        return ((Number) this.L.b(this, M0[29])).floatValue();
    }

    public final float getLabelMarginBottom() {
        return ((Number) this.M.b(this, M0[30])).floatValue();
    }

    public final int getLineColor() {
        return ((Number) this.f8223f.b(this, M0[5])).intValue();
    }

    public final float getLineThickness() {
        return ((Number) this.f8249x.b(this, M0[15])).floatValue();
    }

    public final int getMaxDistance() {
        return ((Number) this.V.a(this, M0[38])).intValue();
    }

    public final int getMinDistance() {
        return ((Number) this.U.a(this, M0[37])).intValue();
    }

    public final float getMinDistanceBetweenLabels() {
        return ((Number) this.N.b(this, M0[31])).floatValue();
    }

    public final boolean getMovable() {
        return this.f8217b0;
    }

    public final a getOnChangeRangeListener() {
        return this.f8225h0;
    }

    public final b getOnRangeLabelsListener() {
        return null;
    }

    public final c getOnTrackRangeListener() {
        return this.f8227i0;
    }

    public final boolean getShowActiveTicks() {
        return ((Boolean) this.e0.a(this, M0[43])).booleanValue();
    }

    public final boolean getShowFixedLine() {
        return ((Boolean) this.f8219c0.a(this, M0[41])).booleanValue();
    }

    public final boolean getShowFixedTicks() {
        return ((Boolean) this.f8224f0.a(this, M0[44])).booleanValue();
    }

    public final boolean getShowLabels() {
        return ((Boolean) this.g0.a(this, M0[45])).booleanValue();
    }

    public final boolean getShowTicks() {
        return ((Boolean) this.f8221d0.a(this, M0[42])).booleanValue();
    }

    public final int getStart() {
        return ((Number) this.S.a(this, M0[35])).intValue();
    }

    public final int getStartFixed() {
        return ((Number) this.W.a(this, M0[39])).intValue();
    }

    public final int getThumbDrawable() {
        return ((Number) this.E.b(this, M0[22])).intValue();
    }

    public final float getThumbSize() {
        return ((Number) this.F.b(this, M0[23])).floatValue();
    }

    public final int getTickColor() {
        return ((Number) this.f8236q.b(this, M0[8])).intValue();
    }

    public final float getTickHeight() {
        return ((Number) this.C.b(this, M0[20])).floatValue();
    }

    public final int getTickMode() {
        return ((Number) this.B.b(this, M0[19])).intValue();
    }

    public final float getTickRadius() {
        return ((Number) this.A.b(this, M0[18])).floatValue();
    }

    public final float getTickWidth() {
        return ((Number) this.D.b(this, M0[21])).floatValue();
    }

    public final void h(final f fVar, final float f10) {
        final ValueAnimator valueAnimator = this.K0;
        valueAnimator.setDuration(200L);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: f9.b
            /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Float, T] */
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                ts.h<Object>[] hVarArr = SimpleRangeView.M0;
                SimpleRangeView.f value = SimpleRangeView.f.this;
                Intrinsics.checkNotNullParameter(value, "$value");
                ValueAnimator this_apply = valueAnimator;
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                SimpleRangeView this$0 = this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = this_apply.getAnimatedValue();
                Intrinsics.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                value.f8272a = Float.valueOf(((Float) animatedValue).floatValue() * f10);
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.d.k(this$0);
            }
        });
        valueAnimator.addListener(new com.fastretailing.design.widget.rangeview.a(fVar, f10, valueAnimator));
        valueAnimator.start();
    }

    public final int i(float f10) {
        return (int) ((f10 - getInnerRangePaddingLeft()) / this.E0);
    }

    public final float j(int i10) {
        return (this.E0 * i10) + getInnerRangePaddingLeft();
    }

    public final void k() {
        Paint paint = new Paint(1);
        this.f8228j0 = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = this.f8228j0;
        if (paint2 != null) {
            paint2.setColor(getLineColor());
            Paint paint3 = new Paint(1);
            this.f8229k0 = paint3;
            paint3.setStyle(Paint.Style.FILL);
            Paint paint4 = this.f8229k0;
            if (paint4 != null) {
                paint4.setColor(getFixedLineColor());
                Paint paint5 = new Paint(1);
                this.f8232n0 = paint5;
                paint5.setStyle(Paint.Style.FILL);
                Paint paint6 = this.f8232n0;
                if (paint6 != null) {
                    paint6.setColor(getFixedTickColor());
                    Paint paint7 = new Paint(1);
                    this.f8230l0 = paint7;
                    paint7.setStyle(Paint.Style.FILL);
                    Paint paint8 = this.f8230l0;
                    if (paint8 != null) {
                        paint8.setColor(getActiveLineColor());
                        Paint paint9 = new Paint(1);
                        this.f8231m0 = paint9;
                        paint9.setStyle(Paint.Style.FILL);
                        Paint paint10 = this.f8231m0;
                        if (paint10 != null) {
                            paint10.setColor(getTickColor());
                            Paint paint11 = new Paint(1);
                            this.f8233o0 = paint11;
                            paint11.setStyle(Paint.Style.FILL);
                            Paint paint12 = this.f8233o0;
                            if (paint12 != null) {
                                paint12.setColor(getActiveTickColor());
                                Paint paint13 = new Paint(1);
                                this.f8235p0 = paint13;
                                paint13.setStyle(Paint.Style.FILL);
                                Paint paint14 = this.f8235p0;
                                if (paint14 != null) {
                                    paint14.setColor(getActiveThumbColor());
                                    Paint paint15 = new Paint(1);
                                    this.f8237q0 = paint15;
                                    paint15.setStyle(Paint.Style.FILL);
                                    Paint paint16 = this.f8237q0;
                                    if (paint16 != null) {
                                        paint16.setColor(getFixedThumbColor());
                                        Paint paint17 = new Paint(1);
                                        this.f8239r0 = paint17;
                                        paint17.setStyle(Paint.Style.FILL);
                                        Paint paint18 = this.f8239r0;
                                        if (paint18 != null) {
                                            paint18.setColor(getActiveFocusThumbColor());
                                            Paint paint19 = this.f8239r0;
                                            if (paint19 != null) {
                                                paint19.setAlpha((int) (getActiveFocusThumbAlpha() * 255));
                                                Paint paint20 = new Paint(1);
                                                this.f8241s0 = paint20;
                                                paint20.setStyle(Paint.Style.FILL);
                                                Paint paint21 = this.f8241s0;
                                                if (paint21 != null) {
                                                    paint21.setColor(getLabelColor());
                                                    Paint paint22 = this.f8241s0;
                                                    if (paint22 != null) {
                                                        paint22.setTextSize(getLabelFontSize());
                                                        Paint paint23 = this.f8241s0;
                                                        if (paint23 != null) {
                                                            paint23.setTextAlign(Paint.Align.CENTER);
                                                            Paint paint24 = this.f8241s0;
                                                            if (paint24 != null) {
                                                                paint24.setTypeface(Typeface.create(Typeface.MONOSPACE, 0));
                                                                Paint paint25 = new Paint(1);
                                                                this.f8243t0 = paint25;
                                                                paint25.setStyle(Paint.Style.FILL);
                                                                Paint paint26 = this.f8243t0;
                                                                if (paint26 != null) {
                                                                    paint26.setColor(getActiveLabelColor());
                                                                    Paint paint27 = this.f8243t0;
                                                                    if (paint27 != null) {
                                                                        paint27.setTextSize(getLabelFontSize());
                                                                        Paint paint28 = this.f8243t0;
                                                                        if (paint28 != null) {
                                                                            paint28.setTextAlign(Paint.Align.CENTER);
                                                                            Paint paint29 = this.f8243t0;
                                                                            if (paint29 != null) {
                                                                                paint29.setTypeface(Typeface.create(Typeface.MONOSPACE, 0));
                                                                                Paint paint30 = new Paint(1);
                                                                                this.f8244u0 = paint30;
                                                                                paint30.setStyle(Paint.Style.FILL);
                                                                                Paint paint31 = this.f8244u0;
                                                                                if (paint31 != null) {
                                                                                    paint31.setColor(getFixedLabelColor());
                                                                                    Paint paint32 = this.f8244u0;
                                                                                    if (paint32 != null) {
                                                                                        paint32.setTextSize(getLabelFontSize());
                                                                                        Paint paint33 = this.f8244u0;
                                                                                        if (paint33 != null) {
                                                                                            paint33.setTextAlign(Paint.Align.CENTER);
                                                                                            Paint paint34 = this.f8244u0;
                                                                                            if (paint34 != null) {
                                                                                                paint34.setTypeface(Typeface.create(Typeface.MONOSPACE, 0));
                                                                                                Paint paint35 = new Paint(1);
                                                                                                this.f8246v0 = paint35;
                                                                                                paint35.setStyle(Paint.Style.FILL);
                                                                                                Paint paint36 = this.f8246v0;
                                                                                                if (paint36 != null) {
                                                                                                    paint36.setColor(getActiveThumbLabelColor());
                                                                                                    Paint paint37 = this.f8246v0;
                                                                                                    if (paint37 != null) {
                                                                                                        paint37.setTextSize(getLabelFontSize());
                                                                                                        Paint paint38 = this.f8246v0;
                                                                                                        if (paint38 != null) {
                                                                                                            paint38.setTextAlign(Paint.Align.CENTER);
                                                                                                            Paint paint39 = this.f8246v0;
                                                                                                            if (paint39 != null) {
                                                                                                                paint39.setTypeface(Typeface.create(Typeface.MONOSPACE, 0));
                                                                                                                Paint paint40 = new Paint(1);
                                                                                                                this.f8248w0 = paint40;
                                                                                                                paint40.setStyle(Paint.Style.FILL);
                                                                                                                Paint paint41 = this.f8248w0;
                                                                                                                if (paint41 != null) {
                                                                                                                    paint41.setColor(getFixedThumbLabelColor());
                                                                                                                    Paint paint42 = this.f8248w0;
                                                                                                                    if (paint42 != null) {
                                                                                                                        paint42.setTextSize(getLabelFontSize());
                                                                                                                        Paint paint43 = this.f8248w0;
                                                                                                                        if (paint43 != null) {
                                                                                                                            paint43.setTextAlign(Paint.Align.CENTER);
                                                                                                                            Paint paint44 = this.f8248w0;
                                                                                                                            if (paint44 != null) {
                                                                                                                                paint44.setTypeface(Typeface.create(Typeface.MONOSPACE, 0));
                                                                                                                                Paint paint45 = new Paint(1);
                                                                                                                                this.f8250x0 = paint45;
                                                                                                                                paint45.setAntiAlias(true);
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            Intrinsics.k("paintFixedThumbText");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        Intrinsics.k("paintFixedThumbText");
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    Intrinsics.k("paintFixedThumbText");
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                Intrinsics.k("paintFixedThumbText");
                                                                                                                throw null;
                                                                                                            }
                                                                                                            Intrinsics.k("paintActiveThumbText");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        Intrinsics.k("paintActiveThumbText");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    Intrinsics.k("paintActiveThumbText");
                                                                                                    throw null;
                                                                                                }
                                                                                                Intrinsics.k("paintActiveThumbText");
                                                                                                throw null;
                                                                                            }
                                                                                            Intrinsics.k("paintFixedText");
                                                                                            throw null;
                                                                                        }
                                                                                        Intrinsics.k("paintFixedText");
                                                                                        throw null;
                                                                                    }
                                                                                    Intrinsics.k("paintFixedText");
                                                                                    throw null;
                                                                                }
                                                                                Intrinsics.k("paintFixedText");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("paintActiveText");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("paintActiveText");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("paintActiveText");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("paintActiveText");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("paintText");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("paintText");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("paintText");
                                                    throw null;
                                                }
                                                Intrinsics.k("paintText");
                                                throw null;
                                            }
                                            Intrinsics.k("paintActiveFocusThumb");
                                            throw null;
                                        }
                                        Intrinsics.k("paintActiveFocusThumb");
                                        throw null;
                                    }
                                    Intrinsics.k("paintFixedThumb");
                                    throw null;
                                }
                                Intrinsics.k("paintActiveThumb");
                                throw null;
                            }
                            Intrinsics.k("paintActiveTick");
                            throw null;
                        }
                        Intrinsics.k("paintTick");
                        throw null;
                    }
                    Intrinsics.k("paintActive");
                    throw null;
                }
                Intrinsics.k("paintFixedTick");
                throw null;
            }
            Intrinsics.k("paintFixed");
            throw null;
        }
        Intrinsics.k("paint");
        throw null;
    }

    public final boolean l(float f10, float f11, int i10) {
        float abs = Math.abs(f10 - j(i10));
        float abs2 = Math.abs(f11 - getPositionY());
        if (abs <= getActiveThumbRadius() && abs2 <= getActiveThumbRadius()) {
            return true;
        }
        return false;
    }

    public final boolean n(int i10) {
        if (getShowFixedLine()) {
            int startFixed = getStartFixed();
            if (i10 <= getEndFixed() && startFixed <= i10) {
                return true;
            }
        } else if (i10 >= 0 && i10 <= getCount() - 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x0367  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(@NotNull Canvas canvas) {
        int start;
        int min;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        int start2;
        int min2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float j10 = j(getStart());
        float j11 = j(getEnd()) - j10;
        float j12 = j(getStartFixed());
        float j13 = j(getEndFixed()) - j12;
        float innerRangePaddingLeft = getInnerRangePaddingLeft();
        float f10 = this.B0;
        float width = getWidth() - (getInnerRangePaddingLeft() + getInnerRangePaddingRight());
        float lineThickness = getLineThickness();
        Paint paint = this.f8228j0;
        if (paint != null) {
            f(canvas, innerRangePaddingLeft, f10, width, lineThickness, paint);
            float f11 = this.D0;
            float fixedLineThickness = getFixedLineThickness();
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            if (getShowFixedLine()) {
                Paint paint2 = this.f8229k0;
                if (paint2 != null) {
                    f(canvas, j12, f11, j13, fixedLineThickness, paint2);
                } else {
                    Intrinsics.k("paintFixed");
                    throw null;
                }
            }
            float f12 = this.C0;
            float activeLineThickness = getActiveLineThickness();
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Paint paint3 = this.f8230l0;
            if (paint3 != null) {
                f(canvas, j10, f12, j11, activeLineThickness, paint3);
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                if (getShowTicks()) {
                    if (getShowFixedLine()) {
                        start2 = getStartFixed();
                    } else {
                        start2 = getStart();
                    }
                    int i10 = start2;
                    if (getShowFixedLine()) {
                        min2 = getEndFixed();
                    } else {
                        min2 = Math.min(getEnd() + 1, getCount());
                    }
                    for (int i11 = 0; i11 < i10; i11++) {
                        float j14 = j(i11);
                        float positionY = getPositionY();
                        float tickRadius = getTickRadius();
                        Paint paint4 = this.f8231m0;
                        if (paint4 != null) {
                            g(j14, positionY, tickRadius, canvas, paint4);
                        } else {
                            Intrinsics.k("paintTick");
                            throw null;
                        }
                    }
                    int count = getCount();
                    for (int i12 = min2; i12 < count; i12++) {
                        float j15 = j(i12);
                        float positionY2 = getPositionY();
                        float tickRadius2 = getTickRadius();
                        Paint paint5 = this.f8231m0;
                        if (paint5 != null) {
                            g(j15, positionY2, tickRadius2, canvas, paint5);
                        } else {
                            Intrinsics.k("paintTick");
                            throw null;
                        }
                    }
                }
                if (getShowFixedLine() && getShowFixedTicks()) {
                    int startFixed = getStartFixed();
                    int start3 = getStart();
                    for (int i13 = startFixed; i13 < start3; i13++) {
                        float j16 = j(i13);
                        float positionY3 = getPositionY();
                        float fixedTickRadius = getFixedTickRadius();
                        Paint paint6 = this.f8232n0;
                        if (paint6 != null) {
                            g(j16, positionY3, fixedTickRadius, canvas, paint6);
                        } else {
                            Intrinsics.k("paintFixedTick");
                            throw null;
                        }
                    }
                    int end = getEnd();
                    int endFixed = getEndFixed();
                    for (int i14 = end; i14 < endFixed; i14++) {
                        float j17 = j(i14);
                        float positionY4 = getPositionY();
                        float fixedTickRadius2 = getFixedTickRadius();
                        Paint paint7 = this.f8232n0;
                        if (paint7 != null) {
                            g(j17, positionY4, fixedTickRadius2, canvas, paint7);
                        } else {
                            Intrinsics.k("paintFixedTick");
                            throw null;
                        }
                    }
                }
                if (getShowActiveTicks()) {
                    int start4 = getStart() + 1;
                    int end2 = getEnd();
                    for (int i15 = start4; i15 < end2; i15++) {
                        float j18 = j(i15);
                        float positionY5 = getPositionY();
                        float tickRadius3 = getTickRadius();
                        Paint paint8 = this.f8233o0;
                        if (paint8 != null) {
                            g(j18, positionY5, tickRadius3, canvas, paint8);
                        } else {
                            Intrinsics.k("paintActiveTick");
                            throw null;
                        }
                    }
                }
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                if (getShowFixedLine()) {
                    Iterator it = p.e(Integer.valueOf(getStartFixed()), Integer.valueOf(getEndFixed())).iterator();
                    while (it.hasNext()) {
                        float j19 = j(((Number) it.next()).intValue());
                        float positionY6 = getPositionY();
                        float fixedThumbRadius = getFixedThumbRadius();
                        Paint paint9 = this.f8237q0;
                        if (paint9 != null) {
                            if (getThumbDrawable() != 0) {
                                Bitmap bitmap = this.J0;
                                Intrinsics.c(bitmap);
                                canvas.drawBitmap(bitmap, j19, positionY6, (Paint) null);
                            } else {
                                canvas.drawCircle(j19, getPositionY(), fixedThumbRadius, paint9);
                                if (getShowFixedTicks()) {
                                    canvas.drawCircle(j19, getPositionY(), fixedThumbRadius, paint9);
                                }
                            }
                        } else {
                            Intrinsics.k("paintFixedThumb");
                            throw null;
                        }
                    }
                }
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                if (getThumbDrawable() == 0) {
                    d(canvas, getStart(), this.f8252y0);
                    d(canvas, getEnd(), this.f8254z0);
                } else {
                    canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 2));
                    Bitmap bitmap2 = this.J0;
                    Intrinsics.c(bitmap2);
                    float f13 = 2;
                    float j20 = j(getStart()) - (getThumbSize() / f13);
                    float positionY7 = getPositionY() - (getThumbSize() / f13);
                    Paint paint10 = this.f8250x0;
                    if (paint10 != null) {
                        canvas.drawBitmap(bitmap2, j20, positionY7, paint10);
                        Bitmap bitmap3 = this.J0;
                        Intrinsics.c(bitmap3);
                        float j21 = j(getEnd()) - (getThumbSize() / f13);
                        float positionY8 = getPositionY() - (getThumbSize() / f13);
                        Paint paint11 = this.f8250x0;
                        if (paint11 != null) {
                            canvas.drawBitmap(bitmap3, j21, positionY8, paint11);
                        } else {
                            Intrinsics.k("paintThumbDrawable");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("paintThumbDrawable");
                        throw null;
                    }
                }
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                if (getShowLabels()) {
                    if (getShowFixedLine()) {
                        start = getStartFixed();
                    } else {
                        start = getStart();
                    }
                    if (getShowFixedLine()) {
                        min = getEndFixed();
                    } else {
                        min = Math.min(getEnd() + 1, getCount());
                    }
                    int count2 = getCount();
                    if (count2 >= 0) {
                        int i16 = 0;
                        while (true) {
                            j(i16);
                            if (i16 == getStart() || i16 == getEnd()) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                e eVar = e.ACTIVE_THUMB;
                                Paint paint12 = this.f8246v0;
                                if (paint12 != null) {
                                    e(canvas, eVar, paint12);
                                } else {
                                    Intrinsics.k("paintActiveThumbText");
                                    throw null;
                                }
                            } else {
                                int start5 = getStart() + 1;
                                if (i16 < getEnd() && start5 <= i16) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    e eVar2 = e.ACTIVE;
                                    Paint paint13 = this.f8243t0;
                                    if (paint13 != null) {
                                        e(canvas, eVar2, paint13);
                                    } else {
                                        Intrinsics.k("paintActiveText");
                                        throw null;
                                    }
                                } else {
                                    if (i16 >= 0 && i16 < start) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12 || (min <= i16 && i16 < getCount())) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        e eVar3 = e.NORMAL;
                                        Paint paint14 = this.f8241s0;
                                        if (paint14 != null) {
                                            e(canvas, eVar3, paint14);
                                        } else {
                                            Intrinsics.k("paintText");
                                            throw null;
                                        }
                                    } else {
                                        if (i16 == getStartFixed() || i16 == getEndFixed()) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            e eVar4 = e.FIXED_THUMB;
                                            Paint paint15 = this.f8248w0;
                                            if (paint15 != null) {
                                                e(canvas, eVar4, paint15);
                                            } else {
                                                Intrinsics.k("paintFixedThumbText");
                                                throw null;
                                            }
                                        } else {
                                            int startFixed2 = getStartFixed();
                                            if (i16 < getStart() && startFixed2 <= i16) {
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            if (!z15) {
                                                int end3 = getEnd();
                                                if (i16 >= getEndFixed() || end3 > i16) {
                                                    z16 = false;
                                                    if (z16) {
                                                        e eVar5 = e.FIXED;
                                                        Paint paint16 = this.f8244u0;
                                                        if (paint16 != null) {
                                                            e(canvas, eVar5, paint16);
                                                        } else {
                                                            Intrinsics.k("paintFixedText");
                                                            throw null;
                                                        }
                                                    }
                                                }
                                            }
                                            z16 = true;
                                            if (z16) {
                                            }
                                        }
                                    }
                                }
                            }
                            if (i16 != count2) {
                                i16++;
                            } else {
                                return;
                            }
                        }
                    }
                }
            } else {
                Intrinsics.k("paintActive");
                throw null;
            }
        } else {
            Intrinsics.k("paint");
            throw null;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        float a10 = a() / 2;
        getShowLabels();
        int max = (int) (Math.max(0.0f, a10) + a10);
        int i12 = 0;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 1073741824) {
                size = 0;
            }
        } else {
            size = Math.min(0, size);
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 1073741824) {
                size2 = max;
            }
        } else {
            size2 = Math.min(max, size2);
        }
        if (size < 0) {
            size = 0;
        }
        if (size2 >= 0) {
            i12 = size2;
        }
        setMeasuredDimension(size, i12);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(@NotNull Parcelable state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!(state instanceof d)) {
            super.onRestoreInstanceState(state);
            return;
        }
        d dVar = (d) state;
        super.onRestoreInstanceState(dVar.getSuperState());
        setLabelColor(dVar.f8255a);
        setActiveLabelColor(dVar.f8256b);
        setActiveThumbLabelColor(dVar.f8257c);
        setFixedLabelColor(dVar.f8258d);
        setFixedThumbLabelColor(dVar.f8259e);
        setLineColor(dVar.f8260f);
        setActiveLineColor(dVar.f8261i);
        setFixedLineColor(dVar.f8262p);
        setTickColor(dVar.f8263q);
        setActiveTickColor(dVar.f8264r);
        setFixedTickColor(dVar.f8265s);
        setActiveThumbColor(dVar.f8266t);
        setActiveFocusThumbColor(dVar.u);
        setFixedThumbColor(dVar.f8267v);
        setActiveFocusThumbAlpha(dVar.f8268w);
        setLineThickness(dVar.f8269x);
        setActiveLineThickness(dVar.f8270y);
        setFixedLineThickness(dVar.f8271z);
        setActiveThumbRadius(dVar.A);
        setActiveThumbFocusRadius(dVar.B);
        setFixedThumbRadius(dVar.C);
        setTickRadius(dVar.D);
        setActiveTickRadius(dVar.E);
        setFixedTickRadius(dVar.F);
        setLabelMarginBottom(dVar.G);
        setLabelFontSize(dVar.H);
        setMinDistanceBetweenLabels(dVar.I);
        setInnerRangePadding(dVar.J);
        setInnerRangePaddingLeft(dVar.K);
        setInnerRangePaddingRight(dVar.L);
        setCount(dVar.M);
        setStartFixed(dVar.N);
        setEndFixed(dVar.O);
        setStart(dVar.P);
        setEnd(dVar.Q);
        setMinDistance(dVar.R);
        setMaxDistance(dVar.S);
        this.f8217b0 = dVar.T;
        setShowFixedLine(dVar.U);
        setShowTicks(dVar.V);
        setShowActiveTicks(dVar.W);
        setShowFixedTicks(dVar.X);
        setShowLabels(dVar.Y);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            return null;
        }
        d dVar = new d(onSaveInstanceState);
        dVar.f8255a = getLabelColor();
        dVar.f8256b = getActiveLabelColor();
        dVar.f8257c = getActiveThumbLabelColor();
        dVar.f8258d = getFixedLabelColor();
        dVar.f8259e = getFixedThumbLabelColor();
        dVar.f8260f = getLineColor();
        dVar.f8261i = getActiveLineColor();
        dVar.f8262p = getFixedLineColor();
        dVar.f8263q = getTickColor();
        dVar.f8264r = getActiveTickColor();
        dVar.f8265s = getFixedTickColor();
        dVar.f8266t = getActiveThumbColor();
        dVar.u = getActiveFocusThumbColor();
        dVar.f8267v = getFixedThumbColor();
        dVar.f8268w = getActiveFocusThumbAlpha();
        dVar.f8269x = getLineThickness();
        dVar.f8270y = getActiveLineThickness();
        dVar.f8271z = getFixedLineThickness();
        dVar.A = getActiveThumbRadius();
        dVar.B = getActiveThumbFocusRadius();
        dVar.C = getFixedThumbRadius();
        dVar.D = getTickRadius();
        getTickMode();
        getTickHeight();
        getTickWidth();
        getThumbDrawable();
        getThumbSize();
        dVar.E = getActiveTickRadius();
        dVar.F = getFixedTickRadius();
        dVar.G = getLabelMarginBottom();
        dVar.H = getLabelFontSize();
        dVar.I = getMinDistanceBetweenLabels();
        dVar.J = this.Q;
        dVar.K = getInnerRangePaddingLeft();
        dVar.L = getInnerRangePaddingRight();
        dVar.M = getCount();
        dVar.N = getStartFixed();
        dVar.O = getEndFixed();
        dVar.P = getStart();
        dVar.Q = getEnd();
        dVar.R = getMinDistance();
        dVar.S = getMaxDistance();
        dVar.T = this.f8217b0;
        dVar.U = getShowFixedLine();
        dVar.V = getShowTicks();
        dVar.W = getShowActiveTicks();
        dVar.X = getShowFixedTicks();
        dVar.Y = getShowLabels();
        return dVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        float a10 = i11 - (a() / 2.0f);
        this.A0 = a10;
        this.B0 = a10 - (getLineThickness() / 2.0f);
        this.C0 = this.A0 - (getActiveLineThickness() / 2.0f);
        this.D0 = this.A0 - (getFixedLineThickness() / 2.0f);
        this.E0 = (i10 - (getInnerRangePaddingRight() + getInnerRangePaddingLeft())) / (getCount() - 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r0 != 3) goto L105;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z10 = false;
        if (!isEnabled()) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        int action = event.getAction();
        final f<Float> fVar = this.f8254z0;
        final f<Float> fVar2 = this.f8252y0;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                }
            }
            this.H0 = false;
            boolean z11 = this.G0;
            final ValueAnimator valueAnimator = this.L0;
            if (z11) {
                this.G0 = false;
                final float activeThumbFocusRadius = getActiveThumbFocusRadius();
                valueAnimator.setDuration(200L);
                valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: f9.c
                    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Float, T] */
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        ts.h<Object>[] hVarArr = SimpleRangeView.M0;
                        SimpleRangeView.f value = SimpleRangeView.f.this;
                        Intrinsics.checkNotNullParameter(value, "$value");
                        ValueAnimator this_apply = valueAnimator;
                        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                        SimpleRangeView this$0 = this;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = this_apply.getAnimatedValue();
                        Intrinsics.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        value.f8272a = Float.valueOf(((Float) animatedValue).floatValue() * activeThumbFocusRadius);
                        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                        e0.d.k(this$0);
                    }
                });
                valueAnimator.addListener(new com.fastretailing.design.widget.rangeview.b(fVar2, valueAnimator));
                valueAnimator.start();
            }
            if (this.F0) {
                this.F0 = false;
                final float activeThumbFocusRadius2 = getActiveThumbFocusRadius();
                valueAnimator.setDuration(200L);
                valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: f9.c
                    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Float, T] */
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        ts.h<Object>[] hVarArr = SimpleRangeView.M0;
                        SimpleRangeView.f value = SimpleRangeView.f.this;
                        Intrinsics.checkNotNullParameter(value, "$value");
                        ValueAnimator this_apply = valueAnimator;
                        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                        SimpleRangeView this$0 = this;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = this_apply.getAnimatedValue();
                        Intrinsics.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        value.f8272a = Float.valueOf(((Float) animatedValue).floatValue() * activeThumbFocusRadius2);
                        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                        e0.d.k(this$0);
                    }
                });
                valueAnimator.addListener(new com.fastretailing.design.widget.rangeview.b(fVar, valueAnimator));
                valueAnimator.start();
            }
            a aVar = this.f8225h0;
            if (aVar != null) {
                aVar.a(this, getStart(), getEnd());
            }
            return true;
        }
        float x10 = event.getX();
        float y10 = event.getY();
        if (this.H0) {
            int end = getEnd() - getStart();
            int c10 = c(c(i(x10) - this.I0) + end);
            int i10 = c10 - end;
            if (n(i10) && n(c10)) {
                setStart(i10);
                setEnd(c10);
                invalidate();
                c cVar = this.f8227i0;
                if (cVar != null) {
                    cVar.a(this, getStart());
                }
                c cVar2 = this.f8227i0;
                if (cVar2 != null) {
                    cVar2.b(this, getEnd());
                }
            }
            return true;
        }
        if (this.G0) {
            int c11 = c(i(x10));
            if (n(c11) && c11 <= getEnd() - getMinimalDistance() && c11 >= getEnd() - getMaximalDistance()) {
                z10 = true;
            }
            if (z10 && getStart() != c11) {
                setStart(c11);
                invalidate();
                c cVar3 = this.f8227i0;
                if (cVar3 != null) {
                    cVar3.a(this, getStart());
                }
            }
            return true;
        }
        if (this.F0) {
            int c12 = c(i(x10));
            if (n(c12) && c12 >= getStart() + getMinimalDistance() && c12 <= getStart() + getMaximalDistance()) {
                z10 = true;
            }
            if (z10 && getEnd() != c12) {
                setEnd(c12);
                invalidate();
                c cVar4 = this.f8227i0;
                if (cVar4 != null) {
                    cVar4.b(this, getEnd());
                }
            }
            return true;
        }
        if (l(x10, y10, getStart())) {
            this.G0 = true;
            h(fVar2, getActiveThumbFocusRadius());
            return true;
        }
        if (l(x10, y10, getEnd())) {
            this.F0 = true;
            h(fVar, getActiveThumbFocusRadius());
            return true;
        }
        if (!this.G0 && !this.F0) {
            int start = getStart();
            int end2 = getEnd();
            int i11 = i(x10);
            if (start <= i11 && i11 < end2) {
                z10 = true;
            }
            if (z10 && this.f8217b0) {
                this.H0 = true;
                this.I0 = i(x10) - getStart();
                return true;
            }
            int c13 = c(i(x10));
            int abs = Math.abs(c13 - getStart());
            int abs2 = Math.abs(c13 - getEnd());
            if (abs < abs2 && getEnd() - c13 >= getMinimalDistance() && getEnd() - c13 <= getMaximalDistance()) {
                setStart(c13);
                this.G0 = true;
                h(fVar2, getActiveThumbFocusRadius());
                c cVar5 = this.f8227i0;
                if (cVar5 != null) {
                    cVar5.a(this, getStart());
                }
            } else if (abs >= abs2 && c13 - getStart() >= getMinimalDistance() && c13 - getStart() <= getMaximalDistance()) {
                setEnd(c13);
                this.F0 = true;
                h(fVar, getActiveThumbFocusRadius());
                c cVar6 = this.f8227i0;
                if (cVar6 != null) {
                    cVar6.b(this, getEnd());
                }
            }
        }
        return true;
    }

    public final void setActiveFocusThumbAlpha(float f10) {
        h<Object> hVar = M0[14];
        this.f8247w.c(Float.valueOf(f10), hVar);
    }

    public final void setActiveFocusThumbColor(int i10) {
        h<Object> hVar = M0[12];
        this.u.c(Integer.valueOf(i10), hVar);
    }

    public final void setActiveLabelColor(int i10) {
        h<Object> hVar = M0[1];
        this.f8216b.c(Integer.valueOf(i10), hVar);
    }

    public final void setActiveLineColor(int i10) {
        h<Object> hVar = M0[6];
        this.f8226i.c(Integer.valueOf(i10), hVar);
    }

    public final void setActiveLineThickness(float f10) {
        h<Object> hVar = M0[16];
        this.f8251y.c(Float.valueOf(f10), hVar);
    }

    public final void setActiveThumbColor(int i10) {
        h<Object> hVar = M0[11];
        this.f8242t.c(Integer.valueOf(i10), hVar);
    }

    public final void setActiveThumbFocusRadius(float f10) {
        h<Object> hVar = M0[24];
        this.G.c(Float.valueOf(f10), hVar);
    }

    public final void setActiveThumbLabelColor(int i10) {
        h<Object> hVar = M0[2];
        this.f8218c.c(Integer.valueOf(i10), hVar);
    }

    public final void setActiveThumbRadius(float f10) {
        h<Object> hVar = M0[25];
        this.H.c(Float.valueOf(f10), hVar);
    }

    public final void setActiveTickColor(int i10) {
        h<Object> hVar = M0[9];
        this.f8238r.c(Integer.valueOf(i10), hVar);
    }

    public final void setActiveTickRadius(float f10) {
        h<Object> hVar = M0[26];
        this.I.c(Float.valueOf(f10), hVar);
    }

    public final void setCount(int i10) {
        h<Object> hVar = M0[34];
        this.R.b(Integer.valueOf(i10), hVar);
    }

    public final void setEnd(int i10) {
        h<Object> hVar = M0[36];
        this.T.b(Integer.valueOf(i10), hVar);
    }

    public final void setEndFixed(int i10) {
        h<Object> hVar = M0[40];
        this.f8215a0.b(Integer.valueOf(i10), hVar);
    }

    public final void setFixedLabelColor(int i10) {
        h<Object> hVar = M0[3];
        this.f8220d.c(Integer.valueOf(i10), hVar);
    }

    public final void setFixedLineColor(int i10) {
        h<Object> hVar = M0[7];
        this.f8234p.c(Integer.valueOf(i10), hVar);
    }

    public final void setFixedLineThickness(float f10) {
        h<Object> hVar = M0[17];
        this.f8253z.c(Float.valueOf(f10), hVar);
    }

    public final void setFixedThumbColor(int i10) {
        h<Object> hVar = M0[13];
        this.f8245v.c(Integer.valueOf(i10), hVar);
    }

    public final void setFixedThumbLabelColor(int i10) {
        h<Object> hVar = M0[4];
        this.f8222e.c(Integer.valueOf(i10), hVar);
    }

    public final void setFixedThumbRadius(float f10) {
        h<Object> hVar = M0[27];
        this.J.c(Float.valueOf(f10), hVar);
    }

    public final void setFixedTickColor(int i10) {
        h<Object> hVar = M0[10];
        this.f8240s.c(Integer.valueOf(i10), hVar);
    }

    public final void setFixedTickRadius(float f10) {
        h<Object> hVar = M0[28];
        this.K.c(Float.valueOf(f10), hVar);
    }

    public final void setInnerRangePadding(float f10) {
        this.Q = f10;
        setInnerRangePaddingLeft(f10);
        setInnerRangePaddingRight(f10);
    }

    public final void setInnerRangePaddingLeft(float f10) {
        h<Object> hVar = M0[32];
        this.O.c(Float.valueOf(f10), hVar);
    }

    public final void setInnerRangePaddingRight(float f10) {
        h<Object> hVar = M0[33];
        this.P.c(Float.valueOf(f10), hVar);
    }

    public final void setLabelColor(int i10) {
        h<Object> hVar = M0[0];
        this.f8214a.c(Integer.valueOf(i10), hVar);
    }

    public final void setLabelFontSize(float f10) {
        h<Object> hVar = M0[29];
        this.L.c(Float.valueOf(f10), hVar);
    }

    public final void setLabelMarginBottom(float f10) {
        h<Object> hVar = M0[30];
        this.M.c(Float.valueOf(f10), hVar);
    }

    public final void setLineColor(int i10) {
        h<Object> hVar = M0[5];
        this.f8223f.c(Integer.valueOf(i10), hVar);
    }

    public final void setLineThickness(float f10) {
        h<Object> hVar = M0[15];
        this.f8249x.c(Float.valueOf(f10), hVar);
    }

    public final void setMaxDistance(int i10) {
        h<Object> hVar = M0[38];
        this.V.b(Integer.valueOf(i10), hVar);
    }

    public final void setMinDistance(int i10) {
        h<Object> hVar = M0[37];
        this.U.b(Integer.valueOf(i10), hVar);
    }

    public final void setMinDistanceBetweenLabels(float f10) {
        h<Object> hVar = M0[31];
        this.N.c(Float.valueOf(f10), hVar);
    }

    public final void setMovable(boolean z10) {
        this.f8217b0 = z10;
    }

    public final void setOnChangeRangeListener(a aVar) {
        this.f8225h0 = aVar;
    }

    public final void setOnTrackRangeListener(c cVar) {
        this.f8227i0 = cVar;
    }

    public final void setShowActiveTicks(boolean z10) {
        h<Object> hVar = M0[43];
        this.e0.b(Boolean.valueOf(z10), hVar);
    }

    public final void setShowFixedLine(boolean z10) {
        h<Object> hVar = M0[41];
        this.f8219c0.b(Boolean.valueOf(z10), hVar);
    }

    public final void setShowFixedTicks(boolean z10) {
        h<Object> hVar = M0[44];
        this.f8224f0.b(Boolean.valueOf(z10), hVar);
    }

    public final void setShowLabels(boolean z10) {
        h<Object> hVar = M0[45];
        this.g0.b(Boolean.valueOf(z10), hVar);
    }

    public final void setShowTicks(boolean z10) {
        h<Object> hVar = M0[42];
        this.f8221d0.b(Boolean.valueOf(z10), hVar);
    }

    public final void setStart(int i10) {
        h<Object> hVar = M0[35];
        this.S.b(Integer.valueOf(i10), hVar);
    }

    public final void setStartFixed(int i10) {
        h<Object> hVar = M0[39];
        this.W.b(Integer.valueOf(i10), hVar);
    }

    public final void setThumbDrawable(int i10) {
        h<Object> hVar = M0[22];
        this.E.c(Integer.valueOf(i10), hVar);
    }

    public final void setThumbSize(float f10) {
        h<Object> hVar = M0[23];
        this.F.c(Float.valueOf(f10), hVar);
    }

    public final void setTickColor(int i10) {
        h<Object> hVar = M0[8];
        this.f8236q.c(Integer.valueOf(i10), hVar);
    }

    public final void setTickHeight(float f10) {
        h<Object> hVar = M0[20];
        this.C.c(Float.valueOf(f10), hVar);
    }

    public final void setTickMode(int i10) {
        h<Object> hVar = M0[19];
        this.B.c(Integer.valueOf(i10), hVar);
    }

    public final void setTickRadius(float f10) {
        h<Object> hVar = M0[18];
        this.A.c(Float.valueOf(f10), hVar);
    }

    public final void setTickWidth(float f10) {
        h<Object> hVar = M0[21];
        this.D.c(Float.valueOf(f10), hVar);
    }

    public final void setOnRangeLabelsListener(b bVar) {
    }
}
