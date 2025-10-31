package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import mp.t;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: ConstraintSet.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f2871d = {0, 4, 8};

    /* renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f2872e;

    /* renamed from: f, reason: collision with root package name */
    public static final SparseIntArray f2873f;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap<String, androidx.constraintlayout.widget.a> f2874a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2875b = true;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap<Integer, a> f2876c = new HashMap<>();

    /* compiled from: ConstraintSet.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f2877a;

        /* renamed from: b, reason: collision with root package name */
        public final d f2878b = new d();

        /* renamed from: c, reason: collision with root package name */
        public final C0029c f2879c = new C0029c();

        /* renamed from: d, reason: collision with root package name */
        public final b f2880d = new b();

        /* renamed from: e, reason: collision with root package name */
        public final e f2881e = new e();

        /* renamed from: f, reason: collision with root package name */
        public HashMap<String, androidx.constraintlayout.widget.a> f2882f = new HashMap<>();

        /* compiled from: ConstraintSet.java */
        /* renamed from: androidx.constraintlayout.widget.c$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0028a {

            /* renamed from: a, reason: collision with root package name */
            public int[] f2883a = new int[10];

            /* renamed from: b, reason: collision with root package name */
            public int[] f2884b = new int[10];

            /* renamed from: c, reason: collision with root package name */
            public int f2885c = 0;

            /* renamed from: d, reason: collision with root package name */
            public int[] f2886d = new int[10];

            /* renamed from: e, reason: collision with root package name */
            public float[] f2887e = new float[10];

            /* renamed from: f, reason: collision with root package name */
            public int f2888f = 0;

            /* renamed from: g, reason: collision with root package name */
            public int[] f2889g = new int[5];
            public String[] h = new String[5];

            /* renamed from: i, reason: collision with root package name */
            public int f2890i = 0;

            /* renamed from: j, reason: collision with root package name */
            public int[] f2891j = new int[4];

            /* renamed from: k, reason: collision with root package name */
            public boolean[] f2892k = new boolean[4];

            /* renamed from: l, reason: collision with root package name */
            public int f2893l = 0;

            public final void a(int i10, float f10) {
                int i11 = this.f2888f;
                int[] iArr = this.f2886d;
                if (i11 >= iArr.length) {
                    this.f2886d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f2887e;
                    this.f2887e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f2886d;
                int i12 = this.f2888f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f2887e;
                this.f2888f = i12 + 1;
                fArr2[i12] = f10;
            }

            public final void b(int i10, int i11) {
                int i12 = this.f2885c;
                int[] iArr = this.f2883a;
                if (i12 >= iArr.length) {
                    this.f2883a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f2884b;
                    this.f2884b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f2883a;
                int i13 = this.f2885c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f2884b;
                this.f2885c = i13 + 1;
                iArr4[i13] = i11;
            }

            public final void c(int i10, String str) {
                int i11 = this.f2890i;
                int[] iArr = this.f2889g;
                if (i11 >= iArr.length) {
                    this.f2889g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.h;
                    this.h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f2889g;
                int i12 = this.f2890i;
                iArr2[i12] = i10;
                String[] strArr2 = this.h;
                this.f2890i = i12 + 1;
                strArr2[i12] = str;
            }

            public final void d(int i10, boolean z10) {
                int i11 = this.f2893l;
                int[] iArr = this.f2891j;
                if (i11 >= iArr.length) {
                    this.f2891j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f2892k;
                    this.f2892k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f2891j;
                int i12 = this.f2893l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f2892k;
                this.f2893l = i12 + 1;
                zArr2[i12] = z10;
            }
        }

        public final void a(ConstraintLayout.b bVar) {
            b bVar2 = this.f2880d;
            bVar.f2815e = bVar2.h;
            bVar.f2816f = bVar2.f2908i;
            bVar.f2818g = bVar2.f2910j;
            bVar.h = bVar2.f2912k;
            bVar.f2820i = bVar2.f2914l;
            bVar.f2822j = bVar2.f2916m;
            bVar.f2824k = bVar2.f2918n;
            bVar.f2826l = bVar2.f2920o;
            bVar.f2828m = bVar2.f2922p;
            bVar.f2830n = bVar2.f2923q;
            bVar.f2832o = bVar2.f2924r;
            bVar.f2839s = bVar2.f2925s;
            bVar.f2840t = bVar2.f2926t;
            bVar.u = bVar2.u;
            bVar.f2841v = bVar2.f2927v;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.F;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.G;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.H;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.I;
            bVar.A = bVar2.R;
            bVar.B = bVar2.Q;
            bVar.f2843x = bVar2.N;
            bVar.f2845z = bVar2.P;
            bVar.E = bVar2.f2928w;
            bVar.F = bVar2.f2929x;
            bVar.f2834p = bVar2.f2931z;
            bVar.f2836q = bVar2.A;
            bVar.f2838r = bVar2.B;
            bVar.G = bVar2.f2930y;
            bVar.T = bVar2.C;
            bVar.U = bVar2.D;
            bVar.I = bVar2.T;
            bVar.H = bVar2.U;
            bVar.K = bVar2.W;
            bVar.J = bVar2.V;
            bVar.W = bVar2.f2915l0;
            bVar.X = bVar2.f2917m0;
            bVar.L = bVar2.X;
            bVar.M = bVar2.Y;
            bVar.P = bVar2.Z;
            bVar.Q = bVar2.f2896a0;
            bVar.N = bVar2.f2898b0;
            bVar.O = bVar2.f2900c0;
            bVar.R = bVar2.f2902d0;
            bVar.S = bVar2.e0;
            bVar.V = bVar2.E;
            bVar.f2811c = bVar2.f2904f;
            bVar.f2807a = bVar2.f2901d;
            bVar.f2809b = bVar2.f2903e;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f2897b;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f2899c;
            String str = bVar2.f2913k0;
            if (str != null) {
                bVar.Y = str;
            }
            bVar.Z = bVar2.f2921o0;
            bVar.setMarginStart(bVar2.K);
            bVar.setMarginEnd(bVar2.J);
            bVar.a();
        }

        public final void b(int i10, ConstraintLayout.b bVar) {
            this.f2877a = i10;
            int i11 = bVar.f2815e;
            b bVar2 = this.f2880d;
            bVar2.h = i11;
            bVar2.f2908i = bVar.f2816f;
            bVar2.f2910j = bVar.f2818g;
            bVar2.f2912k = bVar.h;
            bVar2.f2914l = bVar.f2820i;
            bVar2.f2916m = bVar.f2822j;
            bVar2.f2918n = bVar.f2824k;
            bVar2.f2920o = bVar.f2826l;
            bVar2.f2922p = bVar.f2828m;
            bVar2.f2923q = bVar.f2830n;
            bVar2.f2924r = bVar.f2832o;
            bVar2.f2925s = bVar.f2839s;
            bVar2.f2926t = bVar.f2840t;
            bVar2.u = bVar.u;
            bVar2.f2927v = bVar.f2841v;
            bVar2.f2928w = bVar.E;
            bVar2.f2929x = bVar.F;
            bVar2.f2930y = bVar.G;
            bVar2.f2931z = bVar.f2834p;
            bVar2.A = bVar.f2836q;
            bVar2.B = bVar.f2838r;
            bVar2.C = bVar.T;
            bVar2.D = bVar.U;
            bVar2.E = bVar.V;
            bVar2.f2904f = bVar.f2811c;
            bVar2.f2901d = bVar.f2807a;
            bVar2.f2903e = bVar.f2809b;
            bVar2.f2897b = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f2899c = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.F = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.G = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.H = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.I = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.L = bVar.D;
            bVar2.T = bVar.I;
            bVar2.U = bVar.H;
            bVar2.W = bVar.K;
            bVar2.V = bVar.J;
            bVar2.f2915l0 = bVar.W;
            bVar2.f2917m0 = bVar.X;
            bVar2.X = bVar.L;
            bVar2.Y = bVar.M;
            bVar2.Z = bVar.P;
            bVar2.f2896a0 = bVar.Q;
            bVar2.f2898b0 = bVar.N;
            bVar2.f2900c0 = bVar.O;
            bVar2.f2902d0 = bVar.R;
            bVar2.e0 = bVar.S;
            bVar2.f2913k0 = bVar.Y;
            bVar2.N = bVar.f2843x;
            bVar2.P = bVar.f2845z;
            bVar2.M = bVar.f2842w;
            bVar2.O = bVar.f2844y;
            bVar2.R = bVar.A;
            bVar2.Q = bVar.B;
            bVar2.S = bVar.C;
            bVar2.f2921o0 = bVar.Z;
            bVar2.J = bVar.getMarginEnd();
            bVar2.K = bVar.getMarginStart();
        }

        public final void c(int i10, d.a aVar) {
            b(i10, aVar);
            this.f2878b.f2943c = aVar.f2959r0;
            float f10 = aVar.f2962u0;
            e eVar = this.f2881e;
            eVar.f2946a = f10;
            eVar.f2947b = aVar.f2963v0;
            eVar.f2948c = aVar.f2964w0;
            eVar.f2949d = aVar.f2965x0;
            eVar.f2950e = aVar.f2966y0;
            eVar.f2951f = aVar.f2967z0;
            eVar.f2952g = aVar.A0;
            eVar.f2953i = aVar.B0;
            eVar.f2954j = aVar.C0;
            eVar.f2955k = aVar.D0;
            eVar.f2957m = aVar.f2961t0;
            eVar.f2956l = aVar.f2960s0;
        }

        public final Object clone() {
            a aVar = new a();
            b bVar = aVar.f2880d;
            bVar.getClass();
            b bVar2 = this.f2880d;
            bVar.f2895a = bVar2.f2895a;
            bVar.f2897b = bVar2.f2897b;
            bVar.f2899c = bVar2.f2899c;
            bVar.f2901d = bVar2.f2901d;
            bVar.f2903e = bVar2.f2903e;
            bVar.f2904f = bVar2.f2904f;
            bVar.f2906g = bVar2.f2906g;
            bVar.h = bVar2.h;
            bVar.f2908i = bVar2.f2908i;
            bVar.f2910j = bVar2.f2910j;
            bVar.f2912k = bVar2.f2912k;
            bVar.f2914l = bVar2.f2914l;
            bVar.f2916m = bVar2.f2916m;
            bVar.f2918n = bVar2.f2918n;
            bVar.f2920o = bVar2.f2920o;
            bVar.f2922p = bVar2.f2922p;
            bVar.f2923q = bVar2.f2923q;
            bVar.f2924r = bVar2.f2924r;
            bVar.f2925s = bVar2.f2925s;
            bVar.f2926t = bVar2.f2926t;
            bVar.u = bVar2.u;
            bVar.f2927v = bVar2.f2927v;
            bVar.f2928w = bVar2.f2928w;
            bVar.f2929x = bVar2.f2929x;
            bVar.f2930y = bVar2.f2930y;
            bVar.f2931z = bVar2.f2931z;
            bVar.A = bVar2.A;
            bVar.B = bVar2.B;
            bVar.C = bVar2.C;
            bVar.D = bVar2.D;
            bVar.E = bVar2.E;
            bVar.F = bVar2.F;
            bVar.G = bVar2.G;
            bVar.H = bVar2.H;
            bVar.I = bVar2.I;
            bVar.J = bVar2.J;
            bVar.K = bVar2.K;
            bVar.L = bVar2.L;
            bVar.M = bVar2.M;
            bVar.N = bVar2.N;
            bVar.O = bVar2.O;
            bVar.P = bVar2.P;
            bVar.Q = bVar2.Q;
            bVar.R = bVar2.R;
            bVar.S = bVar2.S;
            bVar.T = bVar2.T;
            bVar.U = bVar2.U;
            bVar.V = bVar2.V;
            bVar.W = bVar2.W;
            bVar.X = bVar2.X;
            bVar.Y = bVar2.Y;
            bVar.Z = bVar2.Z;
            bVar.f2896a0 = bVar2.f2896a0;
            bVar.f2898b0 = bVar2.f2898b0;
            bVar.f2900c0 = bVar2.f2900c0;
            bVar.f2902d0 = bVar2.f2902d0;
            bVar.e0 = bVar2.e0;
            bVar.f2905f0 = bVar2.f2905f0;
            bVar.g0 = bVar2.g0;
            bVar.f2907h0 = bVar2.f2907h0;
            bVar.f2913k0 = bVar2.f2913k0;
            int[] iArr = bVar2.f2909i0;
            if (iArr != null && bVar2.f2911j0 == null) {
                bVar.f2909i0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                bVar.f2909i0 = null;
            }
            bVar.f2911j0 = bVar2.f2911j0;
            bVar.f2915l0 = bVar2.f2915l0;
            bVar.f2917m0 = bVar2.f2917m0;
            bVar.f2919n0 = bVar2.f2919n0;
            bVar.f2921o0 = bVar2.f2921o0;
            C0029c c0029c = aVar.f2879c;
            c0029c.getClass();
            C0029c c0029c2 = this.f2879c;
            c0029c2.getClass();
            c0029c.f2933a = c0029c2.f2933a;
            c0029c.f2935c = c0029c2.f2935c;
            c0029c.f2937e = c0029c2.f2937e;
            c0029c.f2936d = c0029c2.f2936d;
            d dVar = aVar.f2878b;
            dVar.getClass();
            d dVar2 = this.f2878b;
            dVar2.getClass();
            dVar.f2941a = dVar2.f2941a;
            dVar.f2943c = dVar2.f2943c;
            dVar.f2944d = dVar2.f2944d;
            dVar.f2942b = dVar2.f2942b;
            e eVar = aVar.f2881e;
            eVar.getClass();
            e eVar2 = this.f2881e;
            eVar2.getClass();
            eVar.f2946a = eVar2.f2946a;
            eVar.f2947b = eVar2.f2947b;
            eVar.f2948c = eVar2.f2948c;
            eVar.f2949d = eVar2.f2949d;
            eVar.f2950e = eVar2.f2950e;
            eVar.f2951f = eVar2.f2951f;
            eVar.f2952g = eVar2.f2952g;
            eVar.h = eVar2.h;
            eVar.f2953i = eVar2.f2953i;
            eVar.f2954j = eVar2.f2954j;
            eVar.f2955k = eVar2.f2955k;
            eVar.f2956l = eVar2.f2956l;
            eVar.f2957m = eVar2.f2957m;
            aVar.f2877a = this.f2877a;
            return aVar;
        }
    }

    /* compiled from: ConstraintSet.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: p0, reason: collision with root package name */
        public static final SparseIntArray f2894p0;

        /* renamed from: b, reason: collision with root package name */
        public int f2897b;

        /* renamed from: c, reason: collision with root package name */
        public int f2899c;

        /* renamed from: i0, reason: collision with root package name */
        public int[] f2909i0;

        /* renamed from: j0, reason: collision with root package name */
        public String f2911j0;

        /* renamed from: k0, reason: collision with root package name */
        public String f2913k0;

        /* renamed from: a, reason: collision with root package name */
        public boolean f2895a = false;

        /* renamed from: d, reason: collision with root package name */
        public int f2901d = -1;

        /* renamed from: e, reason: collision with root package name */
        public int f2903e = -1;

        /* renamed from: f, reason: collision with root package name */
        public float f2904f = -1.0f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f2906g = true;
        public int h = -1;

        /* renamed from: i, reason: collision with root package name */
        public int f2908i = -1;

        /* renamed from: j, reason: collision with root package name */
        public int f2910j = -1;

        /* renamed from: k, reason: collision with root package name */
        public int f2912k = -1;

        /* renamed from: l, reason: collision with root package name */
        public int f2914l = -1;

        /* renamed from: m, reason: collision with root package name */
        public int f2916m = -1;

        /* renamed from: n, reason: collision with root package name */
        public int f2918n = -1;

        /* renamed from: o, reason: collision with root package name */
        public int f2920o = -1;

        /* renamed from: p, reason: collision with root package name */
        public int f2922p = -1;

        /* renamed from: q, reason: collision with root package name */
        public int f2923q = -1;

        /* renamed from: r, reason: collision with root package name */
        public int f2924r = -1;

        /* renamed from: s, reason: collision with root package name */
        public int f2925s = -1;

        /* renamed from: t, reason: collision with root package name */
        public int f2926t = -1;
        public int u = -1;

        /* renamed from: v, reason: collision with root package name */
        public int f2927v = -1;

        /* renamed from: w, reason: collision with root package name */
        public float f2928w = 0.5f;

        /* renamed from: x, reason: collision with root package name */
        public float f2929x = 0.5f;

        /* renamed from: y, reason: collision with root package name */
        public String f2930y = null;

        /* renamed from: z, reason: collision with root package name */
        public int f2931z = -1;
        public int A = 0;
        public float B = 0.0f;
        public int C = -1;
        public int D = -1;
        public int E = -1;
        public int F = 0;
        public int G = 0;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = Integer.MIN_VALUE;
        public int N = Integer.MIN_VALUE;
        public int O = Integer.MIN_VALUE;
        public int P = Integer.MIN_VALUE;
        public int Q = Integer.MIN_VALUE;
        public int R = Integer.MIN_VALUE;
        public int S = Integer.MIN_VALUE;
        public float T = -1.0f;
        public float U = -1.0f;
        public int V = 0;
        public int W = 0;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;

        /* renamed from: a0, reason: collision with root package name */
        public int f2896a0 = 0;

        /* renamed from: b0, reason: collision with root package name */
        public int f2898b0 = 0;

        /* renamed from: c0, reason: collision with root package name */
        public int f2900c0 = 0;

        /* renamed from: d0, reason: collision with root package name */
        public float f2902d0 = 1.0f;
        public float e0 = 1.0f;

        /* renamed from: f0, reason: collision with root package name */
        public int f2905f0 = -1;
        public int g0 = 0;

        /* renamed from: h0, reason: collision with root package name */
        public int f2907h0 = -1;

        /* renamed from: l0, reason: collision with root package name */
        public boolean f2915l0 = false;

        /* renamed from: m0, reason: collision with root package name */
        public boolean f2917m0 = false;

        /* renamed from: n0, reason: collision with root package name */
        public boolean f2919n0 = true;

        /* renamed from: o0, reason: collision with root package name */
        public int f2921o0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2894p0 = sparseIntArray;
            sparseIntArray.append(43, 24);
            sparseIntArray.append(44, 25);
            sparseIntArray.append(46, 28);
            sparseIntArray.append(47, 29);
            sparseIntArray.append(52, 35);
            sparseIntArray.append(51, 34);
            sparseIntArray.append(24, 4);
            sparseIntArray.append(23, 3);
            sparseIntArray.append(19, 1);
            sparseIntArray.append(61, 6);
            sparseIntArray.append(62, 7);
            sparseIntArray.append(31, 17);
            sparseIntArray.append(32, 18);
            sparseIntArray.append(33, 19);
            sparseIntArray.append(15, 90);
            sparseIntArray.append(0, 26);
            sparseIntArray.append(48, 31);
            sparseIntArray.append(49, 32);
            sparseIntArray.append(30, 10);
            sparseIntArray.append(29, 9);
            sparseIntArray.append(66, 13);
            sparseIntArray.append(69, 16);
            sparseIntArray.append(67, 14);
            sparseIntArray.append(64, 11);
            sparseIntArray.append(68, 15);
            sparseIntArray.append(65, 12);
            sparseIntArray.append(55, 38);
            sparseIntArray.append(41, 37);
            sparseIntArray.append(40, 39);
            sparseIntArray.append(54, 40);
            sparseIntArray.append(39, 20);
            sparseIntArray.append(53, 36);
            sparseIntArray.append(28, 5);
            sparseIntArray.append(42, 91);
            sparseIntArray.append(50, 91);
            sparseIntArray.append(45, 91);
            sparseIntArray.append(22, 91);
            sparseIntArray.append(18, 91);
            sparseIntArray.append(3, 23);
            sparseIntArray.append(5, 27);
            sparseIntArray.append(7, 30);
            sparseIntArray.append(8, 8);
            sparseIntArray.append(4, 33);
            sparseIntArray.append(6, 2);
            sparseIntArray.append(1, 22);
            sparseIntArray.append(2, 21);
            sparseIntArray.append(56, 41);
            sparseIntArray.append(34, 42);
            sparseIntArray.append(17, 41);
            sparseIntArray.append(16, 42);
            sparseIntArray.append(71, 76);
            sparseIntArray.append(25, 61);
            sparseIntArray.append(27, 62);
            sparseIntArray.append(26, 63);
            sparseIntArray.append(60, 69);
            sparseIntArray.append(38, 70);
            sparseIntArray.append(12, 71);
            sparseIntArray.append(10, 72);
            sparseIntArray.append(11, 73);
            sparseIntArray.append(13, 74);
            sparseIntArray.append(9, 75);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f23563i);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                SparseIntArray sparseIntArray = f2894p0;
                int i11 = sparseIntArray.get(index);
                switch (i11) {
                    case 1:
                        this.f2922p = c.i(obtainStyledAttributes, index, this.f2922p);
                        break;
                    case 2:
                        this.I = obtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 3:
                        this.f2920o = c.i(obtainStyledAttributes, index, this.f2920o);
                        break;
                    case 4:
                        this.f2918n = c.i(obtainStyledAttributes, index, this.f2918n);
                        break;
                    case 5:
                        this.f2930y = obtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.C = obtainStyledAttributes.getDimensionPixelOffset(index, this.C);
                        break;
                    case 7:
                        this.D = obtainStyledAttributes.getDimensionPixelOffset(index, this.D);
                        break;
                    case 8:
                        this.J = obtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 9:
                        this.f2927v = c.i(obtainStyledAttributes, index, this.f2927v);
                        break;
                    case 10:
                        this.u = c.i(obtainStyledAttributes, index, this.u);
                        break;
                    case 11:
                        this.P = obtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 12:
                        this.Q = obtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 13:
                        this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 14:
                        this.O = obtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 15:
                        this.R = obtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 16:
                        this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                        break;
                    case 17:
                        this.f2901d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2901d);
                        break;
                    case 18:
                        this.f2903e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2903e);
                        break;
                    case 19:
                        this.f2904f = obtainStyledAttributes.getFloat(index, this.f2904f);
                        break;
                    case 20:
                        this.f2928w = obtainStyledAttributes.getFloat(index, this.f2928w);
                        break;
                    case 21:
                        this.f2899c = obtainStyledAttributes.getLayoutDimension(index, this.f2899c);
                        break;
                    case 22:
                        this.f2897b = obtainStyledAttributes.getLayoutDimension(index, this.f2897b);
                        break;
                    case 23:
                        this.F = obtainStyledAttributes.getDimensionPixelSize(index, this.F);
                        break;
                    case 24:
                        this.h = c.i(obtainStyledAttributes, index, this.h);
                        break;
                    case 25:
                        this.f2908i = c.i(obtainStyledAttributes, index, this.f2908i);
                        break;
                    case 26:
                        this.E = obtainStyledAttributes.getInt(index, this.E);
                        break;
                    case 27:
                        this.G = obtainStyledAttributes.getDimensionPixelSize(index, this.G);
                        break;
                    case 28:
                        this.f2910j = c.i(obtainStyledAttributes, index, this.f2910j);
                        break;
                    case 29:
                        this.f2912k = c.i(obtainStyledAttributes, index, this.f2912k);
                        break;
                    case 30:
                        this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 31:
                        this.f2925s = c.i(obtainStyledAttributes, index, this.f2925s);
                        break;
                    case 32:
                        this.f2926t = c.i(obtainStyledAttributes, index, this.f2926t);
                        break;
                    case 33:
                        this.H = obtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 34:
                        this.f2916m = c.i(obtainStyledAttributes, index, this.f2916m);
                        break;
                    case 35:
                        this.f2914l = c.i(obtainStyledAttributes, index, this.f2914l);
                        break;
                    case 36:
                        this.f2929x = obtainStyledAttributes.getFloat(index, this.f2929x);
                        break;
                    case 37:
                        this.U = obtainStyledAttributes.getFloat(index, this.U);
                        break;
                    case 38:
                        this.T = obtainStyledAttributes.getFloat(index, this.T);
                        break;
                    case 39:
                        this.V = obtainStyledAttributes.getInt(index, this.V);
                        break;
                    case 40:
                        this.W = obtainStyledAttributes.getInt(index, this.W);
                        break;
                    case 41:
                        c.j(this, obtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        c.j(this, obtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i11) {
                            case 61:
                                this.f2931z = c.i(obtainStyledAttributes, index, this.f2931z);
                                break;
                            case 62:
                                this.A = obtainStyledAttributes.getDimensionPixelSize(index, this.A);
                                break;
                            case 63:
                                this.B = obtainStyledAttributes.getFloat(index, this.B);
                                break;
                            default:
                                switch (i11) {
                                    case 69:
                                        this.f2902d0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.e0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.f2905f0 = obtainStyledAttributes.getInt(index, this.f2905f0);
                                        break;
                                    case 73:
                                        this.g0 = obtainStyledAttributes.getDimensionPixelSize(index, this.g0);
                                        break;
                                    case 74:
                                        this.f2911j0 = obtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f2919n0 = obtainStyledAttributes.getBoolean(index, this.f2919n0);
                                        break;
                                    case 76:
                                        this.f2921o0 = obtainStyledAttributes.getInt(index, this.f2921o0);
                                        break;
                                    case 77:
                                        this.f2923q = c.i(obtainStyledAttributes, index, this.f2923q);
                                        break;
                                    case 78:
                                        this.f2924r = c.i(obtainStyledAttributes, index, this.f2924r);
                                        break;
                                    case 79:
                                        this.S = obtainStyledAttributes.getDimensionPixelSize(index, this.S);
                                        break;
                                    case 80:
                                        this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                                        break;
                                    case 81:
                                        this.X = obtainStyledAttributes.getInt(index, this.X);
                                        break;
                                    case 82:
                                        this.Y = obtainStyledAttributes.getInt(index, this.Y);
                                        break;
                                    case 83:
                                        this.f2896a0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2896a0);
                                        break;
                                    case 84:
                                        this.Z = obtainStyledAttributes.getDimensionPixelSize(index, this.Z);
                                        break;
                                    case 85:
                                        this.f2900c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2900c0);
                                        break;
                                    case 86:
                                        this.f2898b0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2898b0);
                                        break;
                                    case 87:
                                        this.f2915l0 = obtainStyledAttributes.getBoolean(index, this.f2915l0);
                                        break;
                                    case 88:
                                        this.f2917m0 = obtainStyledAttributes.getBoolean(index, this.f2917m0);
                                        break;
                                    case 89:
                                        this.f2913k0 = obtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f2906g = obtainStyledAttributes.getBoolean(index, this.f2906g);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                        break;
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: androidx.constraintlayout.widget.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0029c {

        /* renamed from: j, reason: collision with root package name */
        public static final SparseIntArray f2932j;

        /* renamed from: a, reason: collision with root package name */
        public int f2933a = -1;

        /* renamed from: b, reason: collision with root package name */
        public int f2934b = 0;

        /* renamed from: c, reason: collision with root package name */
        public int f2935c = -1;

        /* renamed from: d, reason: collision with root package name */
        public float f2936d = Float.NaN;

        /* renamed from: e, reason: collision with root package name */
        public float f2937e = Float.NaN;

        /* renamed from: f, reason: collision with root package name */
        public float f2938f = Float.NaN;

        /* renamed from: g, reason: collision with root package name */
        public int f2939g = -1;
        public String h = null;

        /* renamed from: i, reason: collision with root package name */
        public int f2940i = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2932j = sparseIntArray;
            sparseIntArray.append(3, 1);
            sparseIntArray.append(5, 2);
            sparseIntArray.append(9, 3);
            sparseIntArray.append(2, 4);
            sparseIntArray.append(1, 5);
            sparseIntArray.append(0, 6);
            sparseIntArray.append(4, 7);
            sparseIntArray.append(8, 8);
            sparseIntArray.append(7, 9);
            sparseIntArray.append(6, 10);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f23571p);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                switch (f2932j.get(index)) {
                    case 1:
                        this.f2937e = obtainStyledAttributes.getFloat(index, this.f2937e);
                        break;
                    case 2:
                        this.f2935c = obtainStyledAttributes.getInt(index, this.f2935c);
                        break;
                    case 3:
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            String str = z.a.f37814b[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f2933a = c.i(obtainStyledAttributes, index, this.f2933a);
                        break;
                    case 6:
                        this.f2934b = obtainStyledAttributes.getInteger(index, this.f2934b);
                        break;
                    case 7:
                        this.f2936d = obtainStyledAttributes.getFloat(index, this.f2936d);
                        break;
                    case 8:
                        this.f2939g = obtainStyledAttributes.getInteger(index, this.f2939g);
                        break;
                    case 9:
                        this.f2938f = obtainStyledAttributes.getFloat(index, this.f2938f);
                        break;
                    case 10:
                        int i11 = obtainStyledAttributes.peekValue(index).type;
                        if (i11 == 1) {
                            this.f2940i = obtainStyledAttributes.getResourceId(index, -1);
                            break;
                        } else if (i11 == 3) {
                            String string = obtainStyledAttributes.getString(index);
                            this.h = string;
                            if (string.indexOf("/") > 0) {
                                this.f2940i = obtainStyledAttributes.getResourceId(index, -1);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            obtainStyledAttributes.getInteger(index, this.f2940i);
                            break;
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public int f2941a = 0;

        /* renamed from: b, reason: collision with root package name */
        public int f2942b = 0;

        /* renamed from: c, reason: collision with root package name */
        public float f2943c = 1.0f;

        /* renamed from: d, reason: collision with root package name */
        public float f2944d = Float.NaN;

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f23575r);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == 1) {
                    this.f2943c = obtainStyledAttributes.getFloat(index, this.f2943c);
                } else if (index == 0) {
                    int i11 = obtainStyledAttributes.getInt(index, this.f2941a);
                    this.f2941a = i11;
                    this.f2941a = c.f2871d[i11];
                } else if (index == 4) {
                    this.f2942b = obtainStyledAttributes.getInt(index, this.f2942b);
                } else if (index == 3) {
                    this.f2944d = obtainStyledAttributes.getFloat(index, this.f2944d);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: n, reason: collision with root package name */
        public static final SparseIntArray f2945n;

        /* renamed from: a, reason: collision with root package name */
        public float f2946a = 0.0f;

        /* renamed from: b, reason: collision with root package name */
        public float f2947b = 0.0f;

        /* renamed from: c, reason: collision with root package name */
        public float f2948c = 0.0f;

        /* renamed from: d, reason: collision with root package name */
        public float f2949d = 1.0f;

        /* renamed from: e, reason: collision with root package name */
        public float f2950e = 1.0f;

        /* renamed from: f, reason: collision with root package name */
        public float f2951f = Float.NaN;

        /* renamed from: g, reason: collision with root package name */
        public float f2952g = Float.NaN;
        public int h = -1;

        /* renamed from: i, reason: collision with root package name */
        public float f2953i = 0.0f;

        /* renamed from: j, reason: collision with root package name */
        public float f2954j = 0.0f;

        /* renamed from: k, reason: collision with root package name */
        public float f2955k = 0.0f;

        /* renamed from: l, reason: collision with root package name */
        public boolean f2956l = false;

        /* renamed from: m, reason: collision with root package name */
        public float f2957m = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2945n = sparseIntArray;
            sparseIntArray.append(6, 1);
            sparseIntArray.append(7, 2);
            sparseIntArray.append(8, 3);
            sparseIntArray.append(4, 4);
            sparseIntArray.append(5, 5);
            sparseIntArray.append(0, 6);
            sparseIntArray.append(1, 7);
            sparseIntArray.append(2, 8);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(9, 10);
            sparseIntArray.append(10, 11);
            sparseIntArray.append(11, 12);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f23579t);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                switch (f2945n.get(index)) {
                    case 1:
                        this.f2946a = obtainStyledAttributes.getFloat(index, this.f2946a);
                        break;
                    case 2:
                        this.f2947b = obtainStyledAttributes.getFloat(index, this.f2947b);
                        break;
                    case 3:
                        this.f2948c = obtainStyledAttributes.getFloat(index, this.f2948c);
                        break;
                    case 4:
                        this.f2949d = obtainStyledAttributes.getFloat(index, this.f2949d);
                        break;
                    case 5:
                        this.f2950e = obtainStyledAttributes.getFloat(index, this.f2950e);
                        break;
                    case 6:
                        this.f2951f = obtainStyledAttributes.getDimension(index, this.f2951f);
                        break;
                    case 7:
                        this.f2952g = obtainStyledAttributes.getDimension(index, this.f2952g);
                        break;
                    case 8:
                        this.f2953i = obtainStyledAttributes.getDimension(index, this.f2953i);
                        break;
                    case 9:
                        this.f2954j = obtainStyledAttributes.getDimension(index, this.f2954j);
                        break;
                    case 10:
                        this.f2955k = obtainStyledAttributes.getDimension(index, this.f2955k);
                        break;
                    case 11:
                        this.f2956l = true;
                        this.f2957m = obtainStyledAttributes.getDimension(index, this.f2957m);
                        break;
                    case 12:
                        this.h = c.i(obtainStyledAttributes, index, this.h);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2872e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f2873f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static int[] e(Barrier barrier, String str) {
        int i10;
        HashMap<String, Integer> hashMap;
        String[] split = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[split.length];
        int i11 = 0;
        int i12 = 0;
        while (i11 < split.length) {
            String trim = split[i11].trim();
            Integer num = null;
            try {
                i10 = d0.c.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i10 = 0;
            }
            if (i10 == 0) {
                i10 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i10 == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                constraintLayout.getClass();
                if ((trim instanceof String) && (hashMap = constraintLayout.u) != null && hashMap.containsKey(trim)) {
                    num = constraintLayout.u.get(trim);
                }
                if (num != null && (num instanceof Integer)) {
                    i10 = num.intValue();
                }
            }
            iArr[i12] = i10;
            i11++;
            i12++;
        }
        if (i12 != split.length) {
            return Arrays.copyOf(iArr, i12);
        }
        return iArr;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:126:0x05d9. Please report as an issue. */
    public static a f(Context context, AttributeSet attributeSet, boolean z10) {
        int[] iArr;
        String str;
        String[] strArr;
        String str2;
        a.C0028a c0028a;
        a aVar = new a();
        if (z10) {
            iArr = t.f23557d;
        } else {
            iArr = t.f23553b;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        String[] strArr2 = z.a.f37814b;
        int[] iArr2 = f2871d;
        SparseIntArray sparseIntArray = f2872e;
        d dVar = aVar.f2878b;
        e eVar = aVar.f2881e;
        C0029c c0029c = aVar.f2879c;
        b bVar = aVar.f2880d;
        String str3 = "unused attribute 0x";
        if (z10) {
            int indexCount = obtainStyledAttributes.getIndexCount();
            String str4 = "Unknown attribute 0x";
            a.C0028a c0028a2 = new a.C0028a();
            c0029c.getClass();
            bVar.getClass();
            dVar.getClass();
            eVar.getClass();
            int i10 = 0;
            while (i10 < indexCount) {
                int i11 = indexCount;
                int index = obtainStyledAttributes.getIndex(i10);
                int i12 = i10;
                switch (f2873f.get(index)) {
                    case 2:
                        strArr = strArr2;
                        c0028a2.b(2, obtainStyledAttributes.getDimensionPixelSize(index, bVar.I));
                        break;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        strArr = strArr2;
                        str2 = str4;
                        StringBuilder sb2 = new StringBuilder(str2);
                        c0028a = c0028a2;
                        sb2.append(Integer.toHexString(index));
                        sb2.append("   ");
                        sb2.append(sparseIntArray.get(index));
                        Log.w("ConstraintSet", sb2.toString());
                        continue;
                    case 5:
                        strArr = strArr2;
                        c0028a2.c(5, obtainStyledAttributes.getString(index));
                        break;
                    case 6:
                        strArr = strArr2;
                        c0028a2.b(6, obtainStyledAttributes.getDimensionPixelOffset(index, bVar.C));
                        break;
                    case 7:
                        strArr = strArr2;
                        c0028a2.b(7, obtainStyledAttributes.getDimensionPixelOffset(index, bVar.D));
                        break;
                    case 8:
                        strArr = strArr2;
                        c0028a2.b(8, obtainStyledAttributes.getDimensionPixelSize(index, bVar.J));
                        break;
                    case 11:
                        strArr = strArr2;
                        c0028a2.b(11, obtainStyledAttributes.getDimensionPixelSize(index, bVar.P));
                        break;
                    case 12:
                        strArr = strArr2;
                        c0028a2.b(12, obtainStyledAttributes.getDimensionPixelSize(index, bVar.Q));
                        break;
                    case 13:
                        strArr = strArr2;
                        c0028a2.b(13, obtainStyledAttributes.getDimensionPixelSize(index, bVar.M));
                        break;
                    case 14:
                        strArr = strArr2;
                        c0028a2.b(14, obtainStyledAttributes.getDimensionPixelSize(index, bVar.O));
                        break;
                    case 15:
                        strArr = strArr2;
                        c0028a2.b(15, obtainStyledAttributes.getDimensionPixelSize(index, bVar.R));
                        break;
                    case 16:
                        strArr = strArr2;
                        c0028a2.b(16, obtainStyledAttributes.getDimensionPixelSize(index, bVar.N));
                        break;
                    case 17:
                        strArr = strArr2;
                        c0028a2.b(17, obtainStyledAttributes.getDimensionPixelOffset(index, bVar.f2901d));
                        break;
                    case 18:
                        strArr = strArr2;
                        c0028a2.b(18, obtainStyledAttributes.getDimensionPixelOffset(index, bVar.f2903e));
                        break;
                    case 19:
                        strArr = strArr2;
                        c0028a2.a(19, obtainStyledAttributes.getFloat(index, bVar.f2904f));
                        break;
                    case 20:
                        strArr = strArr2;
                        c0028a2.a(20, obtainStyledAttributes.getFloat(index, bVar.f2928w));
                        break;
                    case 21:
                        strArr = strArr2;
                        c0028a2.b(21, obtainStyledAttributes.getLayoutDimension(index, bVar.f2899c));
                        break;
                    case 22:
                        strArr = strArr2;
                        c0028a2.b(22, iArr2[obtainStyledAttributes.getInt(index, dVar.f2941a)]);
                        break;
                    case 23:
                        strArr = strArr2;
                        c0028a2.b(23, obtainStyledAttributes.getLayoutDimension(index, bVar.f2897b));
                        break;
                    case 24:
                        strArr = strArr2;
                        c0028a2.b(24, obtainStyledAttributes.getDimensionPixelSize(index, bVar.F));
                        break;
                    case 27:
                        strArr = strArr2;
                        c0028a2.b(27, obtainStyledAttributes.getInt(index, bVar.E));
                        break;
                    case 28:
                        strArr = strArr2;
                        c0028a2.b(28, obtainStyledAttributes.getDimensionPixelSize(index, bVar.G));
                        break;
                    case 31:
                        strArr = strArr2;
                        c0028a2.b(31, obtainStyledAttributes.getDimensionPixelSize(index, bVar.K));
                        break;
                    case 34:
                        strArr = strArr2;
                        c0028a2.b(34, obtainStyledAttributes.getDimensionPixelSize(index, bVar.H));
                        break;
                    case 37:
                        strArr = strArr2;
                        c0028a2.a(37, obtainStyledAttributes.getFloat(index, bVar.f2929x));
                        break;
                    case 38:
                        strArr = strArr2;
                        int resourceId = obtainStyledAttributes.getResourceId(index, aVar.f2877a);
                        aVar.f2877a = resourceId;
                        c0028a2.b(38, resourceId);
                        break;
                    case 39:
                        strArr = strArr2;
                        c0028a2.a(39, obtainStyledAttributes.getFloat(index, bVar.U));
                        break;
                    case 40:
                        strArr = strArr2;
                        c0028a2.a(40, obtainStyledAttributes.getFloat(index, bVar.T));
                        break;
                    case 41:
                        strArr = strArr2;
                        c0028a2.b(41, obtainStyledAttributes.getInt(index, bVar.V));
                        break;
                    case 42:
                        strArr = strArr2;
                        c0028a2.b(42, obtainStyledAttributes.getInt(index, bVar.W));
                        break;
                    case 43:
                        strArr = strArr2;
                        c0028a2.a(43, obtainStyledAttributes.getFloat(index, dVar.f2943c));
                        break;
                    case 44:
                        strArr = strArr2;
                        c0028a2.d(44, true);
                        c0028a2.a(44, obtainStyledAttributes.getDimension(index, eVar.f2957m));
                        break;
                    case 45:
                        strArr = strArr2;
                        c0028a2.a(45, obtainStyledAttributes.getFloat(index, eVar.f2947b));
                        break;
                    case 46:
                        strArr = strArr2;
                        c0028a2.a(46, obtainStyledAttributes.getFloat(index, eVar.f2948c));
                        break;
                    case 47:
                        strArr = strArr2;
                        c0028a2.a(47, obtainStyledAttributes.getFloat(index, eVar.f2949d));
                        break;
                    case 48:
                        strArr = strArr2;
                        c0028a2.a(48, obtainStyledAttributes.getFloat(index, eVar.f2950e));
                        break;
                    case 49:
                        strArr = strArr2;
                        c0028a2.a(49, obtainStyledAttributes.getDimension(index, eVar.f2951f));
                        break;
                    case 50:
                        strArr = strArr2;
                        c0028a2.a(50, obtainStyledAttributes.getDimension(index, eVar.f2952g));
                        break;
                    case 51:
                        strArr = strArr2;
                        c0028a2.a(51, obtainStyledAttributes.getDimension(index, eVar.f2953i));
                        break;
                    case 52:
                        strArr = strArr2;
                        c0028a2.a(52, obtainStyledAttributes.getDimension(index, eVar.f2954j));
                        break;
                    case 53:
                        strArr = strArr2;
                        c0028a2.a(53, obtainStyledAttributes.getDimension(index, eVar.f2955k));
                        break;
                    case 54:
                        strArr = strArr2;
                        c0028a2.b(54, obtainStyledAttributes.getInt(index, bVar.X));
                        break;
                    case 55:
                        strArr = strArr2;
                        c0028a2.b(55, obtainStyledAttributes.getInt(index, bVar.Y));
                        break;
                    case 56:
                        strArr = strArr2;
                        c0028a2.b(56, obtainStyledAttributes.getDimensionPixelSize(index, bVar.Z));
                        break;
                    case 57:
                        strArr = strArr2;
                        c0028a2.b(57, obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2896a0));
                        break;
                    case 58:
                        strArr = strArr2;
                        c0028a2.b(58, obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2898b0));
                        break;
                    case 59:
                        strArr = strArr2;
                        c0028a2.b(59, obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2900c0));
                        break;
                    case 60:
                        strArr = strArr2;
                        c0028a2.a(60, obtainStyledAttributes.getFloat(index, eVar.f2946a));
                        break;
                    case 62:
                        strArr = strArr2;
                        c0028a2.b(62, obtainStyledAttributes.getDimensionPixelSize(index, bVar.A));
                        break;
                    case 63:
                        strArr = strArr2;
                        c0028a2.a(63, obtainStyledAttributes.getFloat(index, bVar.B));
                        break;
                    case 64:
                        strArr = strArr2;
                        c0028a2.b(64, i(obtainStyledAttributes, index, c0029c.f2933a));
                        break;
                    case 65:
                        strArr = strArr2;
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            c0028a2.c(65, obtainStyledAttributes.getString(index));
                            break;
                        } else {
                            c0028a2.c(65, strArr[obtainStyledAttributes.getInteger(index, 0)]);
                            break;
                        }
                    case 66:
                        strArr = strArr2;
                        c0028a2.b(66, obtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        strArr = strArr2;
                        c0028a2.a(67, obtainStyledAttributes.getFloat(index, c0029c.f2937e));
                        break;
                    case 68:
                        strArr = strArr2;
                        c0028a2.a(68, obtainStyledAttributes.getFloat(index, dVar.f2944d));
                        break;
                    case 69:
                        strArr = strArr2;
                        c0028a2.a(69, obtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 70:
                        strArr = strArr2;
                        c0028a2.a(70, obtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 71:
                        strArr = strArr2;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        strArr = strArr2;
                        c0028a2.b(72, obtainStyledAttributes.getInt(index, bVar.f2905f0));
                        break;
                    case 73:
                        strArr = strArr2;
                        c0028a2.b(73, obtainStyledAttributes.getDimensionPixelSize(index, bVar.g0));
                        break;
                    case 74:
                        strArr = strArr2;
                        c0028a2.c(74, obtainStyledAttributes.getString(index));
                        break;
                    case 75:
                        strArr = strArr2;
                        c0028a2.d(75, obtainStyledAttributes.getBoolean(index, bVar.f2919n0));
                        break;
                    case 76:
                        strArr = strArr2;
                        c0028a2.b(76, obtainStyledAttributes.getInt(index, c0029c.f2935c));
                        break;
                    case 77:
                        strArr = strArr2;
                        c0028a2.c(77, obtainStyledAttributes.getString(index));
                        break;
                    case 78:
                        strArr = strArr2;
                        c0028a2.b(78, obtainStyledAttributes.getInt(index, dVar.f2942b));
                        break;
                    case 79:
                        strArr = strArr2;
                        c0028a2.a(79, obtainStyledAttributes.getFloat(index, c0029c.f2936d));
                        break;
                    case 80:
                        strArr = strArr2;
                        c0028a2.d(80, obtainStyledAttributes.getBoolean(index, bVar.f2915l0));
                        break;
                    case 81:
                        strArr = strArr2;
                        c0028a2.d(81, obtainStyledAttributes.getBoolean(index, bVar.f2917m0));
                        break;
                    case 82:
                        strArr = strArr2;
                        c0028a2.b(82, obtainStyledAttributes.getInteger(index, c0029c.f2934b));
                        break;
                    case 83:
                        strArr = strArr2;
                        c0028a2.b(83, i(obtainStyledAttributes, index, eVar.h));
                        break;
                    case 84:
                        strArr = strArr2;
                        c0028a2.b(84, obtainStyledAttributes.getInteger(index, c0029c.f2939g));
                        break;
                    case 85:
                        strArr = strArr2;
                        c0028a2.a(85, obtainStyledAttributes.getFloat(index, c0029c.f2938f));
                        break;
                    case 86:
                        strArr = strArr2;
                        int i13 = obtainStyledAttributes.peekValue(index).type;
                        if (i13 == 1) {
                            int resourceId2 = obtainStyledAttributes.getResourceId(index, -1);
                            c0029c.f2940i = resourceId2;
                            c0028a2.b(89, resourceId2);
                            if (c0029c.f2940i != -1) {
                                c0028a2.b(88, -2);
                                break;
                            }
                        } else if (i13 == 3) {
                            String string = obtainStyledAttributes.getString(index);
                            c0029c.h = string;
                            c0028a2.c(90, string);
                            if (c0029c.h.indexOf("/") > 0) {
                                int resourceId3 = obtainStyledAttributes.getResourceId(index, -1);
                                c0029c.f2940i = resourceId3;
                                c0028a2.b(89, resourceId3);
                                c0028a2.b(88, -2);
                                break;
                            } else {
                                c0028a2.b(88, -1);
                                break;
                            }
                        } else {
                            c0028a2.b(88, obtainStyledAttributes.getInteger(index, c0029c.f2940i));
                            break;
                        }
                        break;
                    case 87:
                        strArr = strArr2;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                        break;
                    case 93:
                        strArr = strArr2;
                        c0028a2.b(93, obtainStyledAttributes.getDimensionPixelSize(index, bVar.L));
                        break;
                    case 94:
                        strArr = strArr2;
                        c0028a2.b(94, obtainStyledAttributes.getDimensionPixelSize(index, bVar.S));
                        break;
                    case 95:
                        strArr = strArr2;
                        j(c0028a2, obtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        strArr = strArr2;
                        j(c0028a2, obtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        strArr = strArr2;
                        c0028a2.b(97, obtainStyledAttributes.getInt(index, bVar.f2921o0));
                        break;
                    case 98:
                        int i14 = c0.d.S;
                        strArr = strArr2;
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            aVar.f2877a = obtainStyledAttributes.getResourceId(index, aVar.f2877a);
                            break;
                        }
                    case 99:
                        c0028a2.d(99, obtainStyledAttributes.getBoolean(index, bVar.f2906g));
                        strArr = strArr2;
                        break;
                }
                str2 = str4;
                c0028a = c0028a2;
                indexCount = i11;
                c0028a2 = c0028a;
                str4 = str2;
                i10 = i12 + 1;
                strArr2 = strArr;
            }
        } else {
            int indexCount2 = obtainStyledAttributes.getIndexCount();
            int i15 = 0;
            while (i15 < indexCount2) {
                int index2 = obtainStyledAttributes.getIndex(i15);
                int i16 = indexCount2;
                if (index2 != 1 && 23 != index2) {
                    if (24 != index2) {
                        c0029c.getClass();
                        bVar.getClass();
                        dVar.getClass();
                        eVar.getClass();
                    }
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        str = str3;
                        bVar.f2922p = i(obtainStyledAttributes, index2, bVar.f2922p);
                        break;
                    case 2:
                        str = str3;
                        bVar.I = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.I);
                        break;
                    case 3:
                        str = str3;
                        bVar.f2920o = i(obtainStyledAttributes, index2, bVar.f2920o);
                        break;
                    case 4:
                        str = str3;
                        bVar.f2918n = i(obtainStyledAttributes, index2, bVar.f2918n);
                        break;
                    case 5:
                        str = str3;
                        bVar.f2930y = obtainStyledAttributes.getString(index2);
                        break;
                    case 6:
                        str = str3;
                        bVar.C = obtainStyledAttributes.getDimensionPixelOffset(index2, bVar.C);
                        break;
                    case 7:
                        str = str3;
                        bVar.D = obtainStyledAttributes.getDimensionPixelOffset(index2, bVar.D);
                        break;
                    case 8:
                        str = str3;
                        bVar.J = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.J);
                        break;
                    case 9:
                        str = str3;
                        bVar.f2927v = i(obtainStyledAttributes, index2, bVar.f2927v);
                        break;
                    case 10:
                        str = str3;
                        bVar.u = i(obtainStyledAttributes, index2, bVar.u);
                        break;
                    case 11:
                        str = str3;
                        bVar.P = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.P);
                        break;
                    case 12:
                        str = str3;
                        bVar.Q = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.Q);
                        break;
                    case 13:
                        str = str3;
                        bVar.M = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.M);
                        break;
                    case 14:
                        str = str3;
                        bVar.O = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.O);
                        break;
                    case 15:
                        str = str3;
                        bVar.R = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.R);
                        break;
                    case 16:
                        str = str3;
                        bVar.N = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.N);
                        break;
                    case 17:
                        str = str3;
                        bVar.f2901d = obtainStyledAttributes.getDimensionPixelOffset(index2, bVar.f2901d);
                        break;
                    case 18:
                        str = str3;
                        bVar.f2903e = obtainStyledAttributes.getDimensionPixelOffset(index2, bVar.f2903e);
                        break;
                    case 19:
                        str = str3;
                        bVar.f2904f = obtainStyledAttributes.getFloat(index2, bVar.f2904f);
                        break;
                    case 20:
                        str = str3;
                        bVar.f2928w = obtainStyledAttributes.getFloat(index2, bVar.f2928w);
                        break;
                    case 21:
                        str = str3;
                        bVar.f2899c = obtainStyledAttributes.getLayoutDimension(index2, bVar.f2899c);
                        break;
                    case 22:
                        str = str3;
                        dVar.f2941a = iArr2[obtainStyledAttributes.getInt(index2, dVar.f2941a)];
                        break;
                    case 23:
                        str = str3;
                        bVar.f2897b = obtainStyledAttributes.getLayoutDimension(index2, bVar.f2897b);
                        break;
                    case 24:
                        str = str3;
                        bVar.F = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.F);
                        break;
                    case 25:
                        str = str3;
                        bVar.h = i(obtainStyledAttributes, index2, bVar.h);
                        break;
                    case 26:
                        str = str3;
                        bVar.f2908i = i(obtainStyledAttributes, index2, bVar.f2908i);
                        break;
                    case 27:
                        str = str3;
                        bVar.E = obtainStyledAttributes.getInt(index2, bVar.E);
                        break;
                    case 28:
                        str = str3;
                        bVar.G = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.G);
                        break;
                    case 29:
                        str = str3;
                        bVar.f2910j = i(obtainStyledAttributes, index2, bVar.f2910j);
                        break;
                    case 30:
                        str = str3;
                        bVar.f2912k = i(obtainStyledAttributes, index2, bVar.f2912k);
                        break;
                    case 31:
                        str = str3;
                        bVar.K = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.K);
                        break;
                    case 32:
                        str = str3;
                        bVar.f2925s = i(obtainStyledAttributes, index2, bVar.f2925s);
                        break;
                    case 33:
                        str = str3;
                        bVar.f2926t = i(obtainStyledAttributes, index2, bVar.f2926t);
                        break;
                    case 34:
                        str = str3;
                        bVar.H = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.H);
                        break;
                    case 35:
                        str = str3;
                        bVar.f2916m = i(obtainStyledAttributes, index2, bVar.f2916m);
                        break;
                    case 36:
                        str = str3;
                        bVar.f2914l = i(obtainStyledAttributes, index2, bVar.f2914l);
                        break;
                    case 37:
                        str = str3;
                        bVar.f2929x = obtainStyledAttributes.getFloat(index2, bVar.f2929x);
                        break;
                    case 38:
                        str = str3;
                        aVar.f2877a = obtainStyledAttributes.getResourceId(index2, aVar.f2877a);
                        break;
                    case 39:
                        str = str3;
                        bVar.U = obtainStyledAttributes.getFloat(index2, bVar.U);
                        break;
                    case 40:
                        str = str3;
                        bVar.T = obtainStyledAttributes.getFloat(index2, bVar.T);
                        break;
                    case 41:
                        str = str3;
                        bVar.V = obtainStyledAttributes.getInt(index2, bVar.V);
                        break;
                    case 42:
                        str = str3;
                        bVar.W = obtainStyledAttributes.getInt(index2, bVar.W);
                        break;
                    case 43:
                        str = str3;
                        dVar.f2943c = obtainStyledAttributes.getFloat(index2, dVar.f2943c);
                        break;
                    case 44:
                        str = str3;
                        eVar.f2956l = true;
                        eVar.f2957m = obtainStyledAttributes.getDimension(index2, eVar.f2957m);
                        break;
                    case 45:
                        str = str3;
                        eVar.f2947b = obtainStyledAttributes.getFloat(index2, eVar.f2947b);
                        break;
                    case 46:
                        str = str3;
                        eVar.f2948c = obtainStyledAttributes.getFloat(index2, eVar.f2948c);
                        break;
                    case 47:
                        str = str3;
                        eVar.f2949d = obtainStyledAttributes.getFloat(index2, eVar.f2949d);
                        break;
                    case 48:
                        str = str3;
                        eVar.f2950e = obtainStyledAttributes.getFloat(index2, eVar.f2950e);
                        break;
                    case 49:
                        str = str3;
                        eVar.f2951f = obtainStyledAttributes.getDimension(index2, eVar.f2951f);
                        break;
                    case 50:
                        str = str3;
                        eVar.f2952g = obtainStyledAttributes.getDimension(index2, eVar.f2952g);
                        break;
                    case 51:
                        str = str3;
                        eVar.f2953i = obtainStyledAttributes.getDimension(index2, eVar.f2953i);
                        break;
                    case 52:
                        str = str3;
                        eVar.f2954j = obtainStyledAttributes.getDimension(index2, eVar.f2954j);
                        break;
                    case 53:
                        str = str3;
                        eVar.f2955k = obtainStyledAttributes.getDimension(index2, eVar.f2955k);
                        break;
                    case 54:
                        str = str3;
                        bVar.X = obtainStyledAttributes.getInt(index2, bVar.X);
                        break;
                    case 55:
                        str = str3;
                        bVar.Y = obtainStyledAttributes.getInt(index2, bVar.Y);
                        break;
                    case 56:
                        str = str3;
                        bVar.Z = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.Z);
                        break;
                    case 57:
                        str = str3;
                        bVar.f2896a0 = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.f2896a0);
                        break;
                    case 58:
                        str = str3;
                        bVar.f2898b0 = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.f2898b0);
                        break;
                    case 59:
                        str = str3;
                        bVar.f2900c0 = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.f2900c0);
                        break;
                    case 60:
                        str = str3;
                        eVar.f2946a = obtainStyledAttributes.getFloat(index2, eVar.f2946a);
                        break;
                    case 61:
                        str = str3;
                        bVar.f2931z = i(obtainStyledAttributes, index2, bVar.f2931z);
                        break;
                    case 62:
                        str = str3;
                        bVar.A = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.A);
                        break;
                    case 63:
                        str = str3;
                        bVar.B = obtainStyledAttributes.getFloat(index2, bVar.B);
                        break;
                    case 64:
                        str = str3;
                        c0029c.f2933a = i(obtainStyledAttributes, index2, c0029c.f2933a);
                        break;
                    case 65:
                        str = str3;
                        if (obtainStyledAttributes.peekValue(index2).type == 3) {
                            obtainStyledAttributes.getString(index2);
                            c0029c.getClass();
                            break;
                        } else {
                            String str5 = strArr2[obtainStyledAttributes.getInteger(index2, 0)];
                            c0029c.getClass();
                            break;
                        }
                    case 66:
                        str = str3;
                        obtainStyledAttributes.getInt(index2, 0);
                        c0029c.getClass();
                        break;
                    case 67:
                        str = str3;
                        c0029c.f2937e = obtainStyledAttributes.getFloat(index2, c0029c.f2937e);
                        break;
                    case 68:
                        str = str3;
                        dVar.f2944d = obtainStyledAttributes.getFloat(index2, dVar.f2944d);
                        break;
                    case 69:
                        str = str3;
                        bVar.f2902d0 = obtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 70:
                        str = str3;
                        bVar.e0 = obtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 71:
                        str = str3;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        str = str3;
                        bVar.f2905f0 = obtainStyledAttributes.getInt(index2, bVar.f2905f0);
                        break;
                    case 73:
                        str = str3;
                        bVar.g0 = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.g0);
                        break;
                    case 74:
                        str = str3;
                        bVar.f2911j0 = obtainStyledAttributes.getString(index2);
                        break;
                    case 75:
                        str = str3;
                        bVar.f2919n0 = obtainStyledAttributes.getBoolean(index2, bVar.f2919n0);
                        break;
                    case 76:
                        str = str3;
                        c0029c.f2935c = obtainStyledAttributes.getInt(index2, c0029c.f2935c);
                        break;
                    case 77:
                        str = str3;
                        bVar.f2913k0 = obtainStyledAttributes.getString(index2);
                        break;
                    case 78:
                        str = str3;
                        dVar.f2942b = obtainStyledAttributes.getInt(index2, dVar.f2942b);
                        break;
                    case 79:
                        str = str3;
                        c0029c.f2936d = obtainStyledAttributes.getFloat(index2, c0029c.f2936d);
                        break;
                    case 80:
                        str = str3;
                        bVar.f2915l0 = obtainStyledAttributes.getBoolean(index2, bVar.f2915l0);
                        break;
                    case 81:
                        str = str3;
                        bVar.f2917m0 = obtainStyledAttributes.getBoolean(index2, bVar.f2917m0);
                        break;
                    case 82:
                        str = str3;
                        c0029c.f2934b = obtainStyledAttributes.getInteger(index2, c0029c.f2934b);
                        break;
                    case 83:
                        str = str3;
                        eVar.h = i(obtainStyledAttributes, index2, eVar.h);
                        break;
                    case 84:
                        str = str3;
                        c0029c.f2939g = obtainStyledAttributes.getInteger(index2, c0029c.f2939g);
                        break;
                    case 85:
                        str = str3;
                        c0029c.f2938f = obtainStyledAttributes.getFloat(index2, c0029c.f2938f);
                        break;
                    case 86:
                        str = str3;
                        int i17 = obtainStyledAttributes.peekValue(index2).type;
                        if (i17 == 1) {
                            c0029c.f2940i = obtainStyledAttributes.getResourceId(index2, -1);
                            break;
                        } else {
                            if (i17 == 3) {
                                String string2 = obtainStyledAttributes.getString(index2);
                                c0029c.h = string2;
                                if (string2.indexOf("/") > 0) {
                                    c0029c.f2940i = obtainStyledAttributes.getResourceId(index2, -1);
                                }
                            } else {
                                obtainStyledAttributes.getInteger(index2, c0029c.f2940i);
                            }
                            break;
                        }
                    case 87:
                        StringBuilder sb3 = new StringBuilder(str3);
                        str = str3;
                        sb3.append(Integer.toHexString(index2));
                        sb3.append("   ");
                        sb3.append(sparseIntArray.get(index2));
                        Log.w("ConstraintSet", sb3.toString());
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        str = str3;
                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        break;
                    case 91:
                        bVar.f2923q = i(obtainStyledAttributes, index2, bVar.f2923q);
                        str = str3;
                        break;
                    case 92:
                        bVar.f2924r = i(obtainStyledAttributes, index2, bVar.f2924r);
                        str = str3;
                        break;
                    case 93:
                        bVar.L = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.L);
                        str = str3;
                        break;
                    case 94:
                        bVar.S = obtainStyledAttributes.getDimensionPixelSize(index2, bVar.S);
                        str = str3;
                        break;
                    case 95:
                        j(bVar, obtainStyledAttributes, index2, 0);
                        str = str3;
                        break;
                    case 96:
                        j(bVar, obtainStyledAttributes, index2, 1);
                        str = str3;
                        break;
                    case 97:
                        bVar.f2921o0 = obtainStyledAttributes.getInt(index2, bVar.f2921o0);
                        str = str3;
                        break;
                }
                i15++;
                indexCount2 = i16;
                str3 = str;
            }
            if (bVar.f2911j0 != null) {
                bVar.f2909i0 = null;
            }
        }
        obtainStyledAttributes.recycle();
        return aVar;
    }

    public static int i(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        if (resourceId == -1) {
            return typedArray.getInt(i10, -1);
        }
        return resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(Object obj, TypedArray typedArray, int i10, int i11) {
        int dimensionPixelSize;
        if (obj == null) {
            return;
        }
        int i12 = typedArray.peekValue(i10).type;
        boolean z10 = true;
        int i13 = 0;
        if (i12 != 3) {
            if (i12 != 5) {
                dimensionPixelSize = typedArray.getInt(i10, 0);
                if (dimensionPixelSize != -4) {
                    if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                        z10 = false;
                    }
                } else {
                    i13 = -2;
                }
                if (!(obj instanceof ConstraintLayout.b)) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                    if (i11 == 0) {
                        ((ViewGroup.MarginLayoutParams) bVar).width = i13;
                        bVar.W = z10;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) bVar).height = i13;
                        bVar.X = z10;
                        return;
                    }
                }
                if (obj instanceof b) {
                    b bVar2 = (b) obj;
                    if (i11 == 0) {
                        bVar2.f2897b = i13;
                        bVar2.f2915l0 = z10;
                        return;
                    } else {
                        bVar2.f2899c = i13;
                        bVar2.f2917m0 = z10;
                        return;
                    }
                }
                if (obj instanceof a.C0028a) {
                    a.C0028a c0028a = (a.C0028a) obj;
                    if (i11 == 0) {
                        c0028a.b(23, i13);
                        c0028a.d(80, z10);
                        return;
                    } else {
                        c0028a.b(21, i13);
                        c0028a.d(81, z10);
                        return;
                    }
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i10, 0);
            z10 = false;
            i13 = dimensionPixelSize;
            if (!(obj instanceof ConstraintLayout.b)) {
            }
        } else {
            String string = typedArray.getString(i10);
            if (string != null) {
                int indexOf = string.indexOf(61);
                int length = string.length();
                if (indexOf > 0 && indexOf < length - 1) {
                    String substring = string.substring(0, indexOf);
                    String substring2 = string.substring(indexOf + 1);
                    if (substring2.length() > 0) {
                        String trim = substring.trim();
                        String trim2 = substring2.trim();
                        if ("ratio".equalsIgnoreCase(trim)) {
                            if (obj instanceof ConstraintLayout.b) {
                                ConstraintLayout.b bVar3 = (ConstraintLayout.b) obj;
                                if (i11 == 0) {
                                    ((ViewGroup.MarginLayoutParams) bVar3).width = 0;
                                } else {
                                    ((ViewGroup.MarginLayoutParams) bVar3).height = 0;
                                }
                                k(bVar3, trim2);
                                return;
                            }
                            if (obj instanceof b) {
                                ((b) obj).f2930y = trim2;
                                return;
                            } else {
                                if (obj instanceof a.C0028a) {
                                    ((a.C0028a) obj).c(5, trim2);
                                    return;
                                }
                                return;
                            }
                        }
                        try {
                            if ("weight".equalsIgnoreCase(trim)) {
                                float parseFloat = Float.parseFloat(trim2);
                                if (obj instanceof ConstraintLayout.b) {
                                    ConstraintLayout.b bVar4 = (ConstraintLayout.b) obj;
                                    if (i11 == 0) {
                                        ((ViewGroup.MarginLayoutParams) bVar4).width = 0;
                                        bVar4.H = parseFloat;
                                    } else {
                                        ((ViewGroup.MarginLayoutParams) bVar4).height = 0;
                                        bVar4.I = parseFloat;
                                    }
                                } else if (obj instanceof b) {
                                    b bVar5 = (b) obj;
                                    if (i11 == 0) {
                                        bVar5.f2897b = 0;
                                        bVar5.U = parseFloat;
                                    } else {
                                        bVar5.f2899c = 0;
                                        bVar5.T = parseFloat;
                                    }
                                } else if (obj instanceof a.C0028a) {
                                    a.C0028a c0028a2 = (a.C0028a) obj;
                                    if (i11 == 0) {
                                        c0028a2.b(23, 0);
                                        c0028a2.a(39, parseFloat);
                                    } else {
                                        c0028a2.b(21, 0);
                                        c0028a2.a(40, parseFloat);
                                    }
                                }
                            } else if ("parent".equalsIgnoreCase(trim)) {
                                float max = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(trim2)));
                                if (obj instanceof ConstraintLayout.b) {
                                    ConstraintLayout.b bVar6 = (ConstraintLayout.b) obj;
                                    if (i11 == 0) {
                                        ((ViewGroup.MarginLayoutParams) bVar6).width = 0;
                                        bVar6.R = max;
                                        bVar6.L = 2;
                                    } else {
                                        ((ViewGroup.MarginLayoutParams) bVar6).height = 0;
                                        bVar6.S = max;
                                        bVar6.M = 2;
                                    }
                                } else if (obj instanceof b) {
                                    b bVar7 = (b) obj;
                                    if (i11 == 0) {
                                        bVar7.f2897b = 0;
                                        bVar7.f2902d0 = max;
                                        bVar7.X = 2;
                                    } else {
                                        bVar7.f2899c = 0;
                                        bVar7.e0 = max;
                                        bVar7.Y = 2;
                                    }
                                } else if (obj instanceof a.C0028a) {
                                    a.C0028a c0028a3 = (a.C0028a) obj;
                                    if (i11 == 0) {
                                        c0028a3.b(23, 0);
                                        c0028a3.b(54, 2);
                                    } else {
                                        c0028a3.b(21, 0);
                                        c0028a3.b(55, 2);
                                    }
                                }
                            }
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
            }
        }
    }

    public static void k(ConstraintLayout.b bVar, String str) {
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i10 = 0;
            int i11 = -1;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (!substring.equalsIgnoreCase("W")) {
                    if (substring.equalsIgnoreCase("H")) {
                        i10 = 1;
                    } else {
                        i10 = -1;
                    }
                }
                i11 = i10;
                i10 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            try {
                if (indexOf2 >= 0 && indexOf2 < length - 1) {
                    String substring2 = str.substring(i10, indexOf2);
                    String substring3 = str.substring(indexOf2 + 1);
                    if (substring2.length() > 0 && substring3.length() > 0) {
                        float parseFloat = Float.parseFloat(substring2);
                        float parseFloat2 = Float.parseFloat(substring3);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            if (i11 == 1) {
                                Math.abs(parseFloat2 / parseFloat);
                            } else {
                                Math.abs(parseFloat / parseFloat2);
                            }
                        }
                    }
                } else {
                    String substring4 = str.substring(i10);
                    if (substring4.length() > 0) {
                        Float.parseFloat(substring4);
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        bVar.G = str;
    }

    public static String l(int i10) {
        switch (i10) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public final void a(ConstraintLayout constraintLayout) {
        b(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public final void b(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> hashMap = this.f2876c;
        HashSet hashSet = new HashSet(hashMap.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!hashMap.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + c0.a.b(childAt));
            } else {
                if (this.f2875b && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1) {
                    if (hashMap.containsKey(Integer.valueOf(id2))) {
                        hashSet.remove(Integer.valueOf(id2));
                        a aVar = hashMap.get(Integer.valueOf(id2));
                        if (aVar != null) {
                            if (childAt instanceof Barrier) {
                                b bVar = aVar.f2880d;
                                bVar.f2907h0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id2);
                                barrier.setType(bVar.f2905f0);
                                barrier.setMargin(bVar.g0);
                                barrier.setAllowsGoneWidget(bVar.f2919n0);
                                int[] iArr = bVar.f2909i0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = bVar.f2911j0;
                                    if (str != null) {
                                        int[] e10 = e(barrier, str);
                                        bVar.f2909i0 = e10;
                                        barrier.setReferencedIds(e10);
                                    }
                                }
                            }
                            ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                            bVar2.a();
                            aVar.a(bVar2);
                            androidx.constraintlayout.widget.a.b(childAt, aVar.f2882f);
                            childAt.setLayoutParams(bVar2);
                            d dVar = aVar.f2878b;
                            if (dVar.f2942b == 0) {
                                childAt.setVisibility(dVar.f2941a);
                            }
                            childAt.setAlpha(dVar.f2943c);
                            e eVar = aVar.f2881e;
                            childAt.setRotation(eVar.f2946a);
                            childAt.setRotationX(eVar.f2947b);
                            childAt.setRotationY(eVar.f2948c);
                            childAt.setScaleX(eVar.f2949d);
                            childAt.setScaleY(eVar.f2950e);
                            if (eVar.h != -1) {
                                if (((View) childAt.getParent()).findViewById(eVar.h) != null) {
                                    float bottom = (r7.getBottom() + r7.getTop()) / 2.0f;
                                    float right = (r7.getRight() + r7.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(right - childAt.getLeft());
                                        childAt.setPivotY(bottom - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.f2951f)) {
                                    childAt.setPivotX(eVar.f2951f);
                                }
                                if (!Float.isNaN(eVar.f2952g)) {
                                    childAt.setPivotY(eVar.f2952g);
                                }
                            }
                            childAt.setTranslationX(eVar.f2953i);
                            childAt.setTranslationY(eVar.f2954j);
                            childAt.setTranslationZ(eVar.f2955k);
                            if (eVar.f2956l) {
                                childAt.setElevation(eVar.f2957m);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            a aVar2 = hashMap.get(num);
            if (aVar2 != null) {
                b bVar3 = aVar2.f2880d;
                if (bVar3.f2907h0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = bVar3.f2909i0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.f2911j0;
                        if (str2 != null) {
                            int[] e11 = e(barrier2, str2);
                            bVar3.f2909i0 = e11;
                            barrier2.setReferencedIds(e11);
                        }
                    }
                    barrier2.setType(bVar3.f2905f0);
                    barrier2.setMargin(bVar3.g0);
                    d0.d dVar2 = ConstraintLayout.f2791x;
                    ConstraintLayout.b bVar4 = new ConstraintLayout.b(-2, -2);
                    barrier2.k();
                    aVar2.a(bVar4);
                    constraintLayout.addView(barrier2, bVar4);
                }
                if (bVar3.f2895a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    d0.d dVar3 = ConstraintLayout.f2791x;
                    ConstraintLayout.b bVar5 = new ConstraintLayout.b(-2, -2);
                    aVar2.a(bVar5);
                    constraintLayout.addView(guideline, bVar5);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof androidx.constraintlayout.widget.b) {
                ((androidx.constraintlayout.widget.b) childAt2).g(constraintLayout);
            }
        }
    }

    public final void c(ConstraintLayout constraintLayout) {
        int i10;
        int i11;
        c cVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> hashMap = cVar.f2876c;
        hashMap.clear();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = constraintLayout.getChildAt(i12);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (cVar.f2875b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!hashMap.containsKey(Integer.valueOf(id2))) {
                hashMap.put(Integer.valueOf(id2), new a());
            }
            a aVar = hashMap.get(Integer.valueOf(id2));
            if (aVar == null) {
                i10 = childCount;
            } else {
                HashMap<String, androidx.constraintlayout.widget.a> hashMap2 = cVar.f2874a;
                HashMap<String, androidx.constraintlayout.widget.a> hashMap3 = new HashMap<>();
                Class<?> cls = childAt.getClass();
                for (String str : hashMap2.keySet()) {
                    androidx.constraintlayout.widget.a aVar2 = hashMap2.get(str);
                    try {
                    } catch (IllegalAccessException e10) {
                        e = e10;
                        i11 = childCount;
                    } catch (NoSuchMethodException e11) {
                        e = e11;
                        i11 = childCount;
                    } catch (InvocationTargetException e12) {
                        e = e12;
                        i11 = childCount;
                    }
                    if (str.equals("BackgroundColor")) {
                        hashMap3.put(str, new androidx.constraintlayout.widget.a(aVar2, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                    } else {
                        i11 = childCount;
                        try {
                            hashMap3.put(str, new androidx.constraintlayout.widget.a(aVar2, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0])));
                        } catch (IllegalAccessException e13) {
                            e = e13;
                            e.printStackTrace();
                            childCount = i11;
                        } catch (NoSuchMethodException e14) {
                            e = e14;
                            e.printStackTrace();
                            childCount = i11;
                        } catch (InvocationTargetException e15) {
                            e = e15;
                            e.printStackTrace();
                            childCount = i11;
                        }
                        childCount = i11;
                    }
                }
                i10 = childCount;
                aVar.f2882f = hashMap3;
                aVar.b(id2, bVar);
                int visibility = childAt.getVisibility();
                d dVar = aVar.f2878b;
                dVar.f2941a = visibility;
                dVar.f2943c = childAt.getAlpha();
                float rotation = childAt.getRotation();
                e eVar = aVar.f2881e;
                eVar.f2946a = rotation;
                eVar.f2947b = childAt.getRotationX();
                eVar.f2948c = childAt.getRotationY();
                eVar.f2949d = childAt.getScaleX();
                eVar.f2950e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    eVar.f2951f = pivotX;
                    eVar.f2952g = pivotY;
                }
                eVar.f2953i = childAt.getTranslationX();
                eVar.f2954j = childAt.getTranslationY();
                eVar.f2955k = childAt.getTranslationZ();
                if (eVar.f2956l) {
                    eVar.f2957m = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    boolean allowsGoneWidget = barrier.getAllowsGoneWidget();
                    b bVar2 = aVar.f2880d;
                    bVar2.f2919n0 = allowsGoneWidget;
                    bVar2.f2909i0 = barrier.getReferencedIds();
                    bVar2.f2905f0 = barrier.getType();
                    bVar2.g0 = barrier.getMargin();
                }
            }
            i12++;
            cVar = this;
            childCount = i10;
        }
    }

    public final void d(int i10, int i11, int i12, int i13) {
        HashMap<Integer, a> hashMap = this.f2876c;
        if (!hashMap.containsKey(Integer.valueOf(i10))) {
            hashMap.put(Integer.valueOf(i10), new a());
        }
        a aVar = hashMap.get(Integer.valueOf(i10));
        if (aVar == null) {
            return;
        }
        b bVar = aVar.f2880d;
        switch (i11) {
            case 1:
                if (i13 == 1) {
                    bVar.h = i12;
                    bVar.f2908i = -1;
                    return;
                } else if (i13 == 2) {
                    bVar.f2908i = i12;
                    bVar.h = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + l(i13) + " undefined");
                }
            case 2:
                if (i13 == 1) {
                    bVar.f2910j = i12;
                    bVar.f2912k = -1;
                    return;
                } else if (i13 == 2) {
                    bVar.f2912k = i12;
                    bVar.f2910j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + l(i13) + " undefined");
                }
            case 3:
                if (i13 == 3) {
                    bVar.f2914l = i12;
                    bVar.f2916m = -1;
                    bVar.f2922p = -1;
                    bVar.f2923q = -1;
                    bVar.f2924r = -1;
                    return;
                }
                if (i13 == 4) {
                    bVar.f2916m = i12;
                    bVar.f2914l = -1;
                    bVar.f2922p = -1;
                    bVar.f2923q = -1;
                    bVar.f2924r = -1;
                    return;
                }
                throw new IllegalArgumentException("right to " + l(i13) + " undefined");
            case 4:
                if (i13 == 4) {
                    bVar.f2920o = i12;
                    bVar.f2918n = -1;
                    bVar.f2922p = -1;
                    bVar.f2923q = -1;
                    bVar.f2924r = -1;
                    return;
                }
                if (i13 == 3) {
                    bVar.f2918n = i12;
                    bVar.f2920o = -1;
                    bVar.f2922p = -1;
                    bVar.f2923q = -1;
                    bVar.f2924r = -1;
                    return;
                }
                throw new IllegalArgumentException("right to " + l(i13) + " undefined");
            case 5:
                if (i13 == 5) {
                    bVar.f2922p = i12;
                    bVar.f2920o = -1;
                    bVar.f2918n = -1;
                    bVar.f2914l = -1;
                    bVar.f2916m = -1;
                    return;
                }
                if (i13 == 3) {
                    bVar.f2923q = i12;
                    bVar.f2920o = -1;
                    bVar.f2918n = -1;
                    bVar.f2914l = -1;
                    bVar.f2916m = -1;
                    return;
                }
                if (i13 == 4) {
                    bVar.f2924r = i12;
                    bVar.f2920o = -1;
                    bVar.f2918n = -1;
                    bVar.f2914l = -1;
                    bVar.f2916m = -1;
                    return;
                }
                throw new IllegalArgumentException("right to " + l(i13) + " undefined");
            case 6:
                if (i13 == 6) {
                    bVar.f2926t = i12;
                    bVar.f2925s = -1;
                    return;
                } else if (i13 == 7) {
                    bVar.f2925s = i12;
                    bVar.f2926t = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + l(i13) + " undefined");
                }
            case 7:
                if (i13 == 7) {
                    bVar.f2927v = i12;
                    bVar.u = -1;
                    return;
                } else if (i13 == 6) {
                    bVar.u = i12;
                    bVar.f2927v = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + l(i13) + " undefined");
                }
            default:
                throw new IllegalArgumentException(l(i11) + " to " + l(i13) + " unknown");
        }
    }

    public final a g(int i10) {
        HashMap<Integer, a> hashMap = this.f2876c;
        if (!hashMap.containsKey(Integer.valueOf(i10))) {
            hashMap.put(Integer.valueOf(i10), new a());
        }
        return hashMap.get(Integer.valueOf(i10));
    }

    public final void h(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        String name = xml.getName();
                        a f10 = f(context, Xml.asAttributeSet(xml), false);
                        if (name.equalsIgnoreCase("Guideline")) {
                            f10.f2880d.f2895a = true;
                        }
                        this.f2876c.put(Integer.valueOf(f10.f2877a), f10);
                    }
                } else {
                    xml.getName();
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
